package com.sportclub.app.ui.stripe

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportclub.app.domain.usecase.VerificarPagoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

// ─── UI State ─────────────────────────────────────────────────────────────────

data class StripePaymentUiState(
    val webPageLoading: Boolean = false,
    val estadoTexto:    String  = "Procesando pago…",
    val mostrarCerrar:  Boolean = false,
    val pollingActivo:  Boolean = false
)

// ─── Eventos únicos ───────────────────────────────────────────────────────────

sealed class StripePaymentEvent {
    object PagoExitoso   : StripePaymentEvent()
    object PagoCancelado : StripePaymentEvent()
    data class Error(val mensaje: String) : StripePaymentEvent()
}

/**
 * StripePaymentViewModel — refactorizado.
 *
 * Cambios respecto al original:
 *   - @HiltViewModel: inyección automática → FIX C-05
 *   - Depende de VerificarPagoUseCase (no de StripeRepository directamente) → FIX C-02
 *   - UseCase encapsula la persistencia Room post-pago → SRP en ViewModel
 *   - JWT: AuthInterceptor lo maneja transparentemente en Retrofit → FIX C-01
 *   - El polling y la lógica de deep link se mantienen (funcionaban bien)
 */
@HiltViewModel
class StripePaymentViewModel @Inject constructor(
    private val verificarPagoUseCase: VerificarPagoUseCase
) : ViewModel() {

    companion object {
        private const val POLLING_INTERVAL_MS   = 3_000L
        private const val POLLING_DELAY_INICIAL = 5_000L
        private const val MAX_INTENTOS          = 60      // 60 × 3s = 3 min
    }

    private val _uiState = MutableStateFlow(StripePaymentUiState())
    val uiState: StateFlow<StripePaymentUiState> = _uiState.asStateFlow()

    private val _eventos = MutableSharedFlow<StripePaymentEvent>()
    val eventos: SharedFlow<StripePaymentEvent> = _eventos.asSharedFlow()

    private var sessionId:  String = ""
    private var entityType: String = ""
    private var entityId:   Int    = 0
    private var pollingJob: Job?   = null

    // ── Inicializar sesión de pago ────────────────────────────────────────────

    fun iniciar(sessionId: String, entityType: String, entityId: Int) {
        this.sessionId  = sessionId
        this.entityType = entityType
        this.entityId   = entityId
        iniciarPolling()
    }

    // ── Polling de verificación ───────────────────────────────────────────────

    private fun iniciarPolling() {
        if (sessionId.isBlank()) return

        pollingJob = viewModelScope.launch {
            _uiState.update { it.copy(pollingActivo = true) }
            delay(POLLING_DELAY_INICIAL)

            repeat(MAX_INTENTOS) { intento ->
                val output = verificarPagoUseCase(sessionId, entityType, entityId)

                when (output) {
                    is VerificarPagoUseCase.Output.Confirmado -> {
                        _uiState.update { it.copy(pollingActivo = false) }
                        _eventos.emit(StripePaymentEvent.PagoExitoso)
                        return@launch
                    }
                    is VerificarPagoUseCase.Output.Fallido -> {
                        // Error de red — no interrumpir polling, continuar intentando
                        // El AuthInterceptor ya habrá reintentado el refresh del JWT
                    }
                    is VerificarPagoUseCase.Output.Pendiente -> Unit
                }

                if (intento == MAX_INTENTOS - 1) {
                    _uiState.update {
                        it.copy(
                            estadoTexto   = "Tiempo de espera agotado.\nSi realizaste el pago verificá tu email.",
                            mostrarCerrar = true,
                            pollingActivo = false
                        )
                    }
                } else {
                    delay(POLLING_INTERVAL_MS)
                }
            }
        }
    }

    // ── Deep link handlers ────────────────────────────────────────────────────

    fun onDeepLinkExito() {
        pollingJob?.cancel()
        viewModelScope.launch {
            // Verificación final para obtener el paymentIntentId real de Stripe
            val output = verificarPagoUseCase(sessionId, entityType, entityId)
            _uiState.update { it.copy(pollingActivo = false) }

            if (output is VerificarPagoUseCase.Output.Confirmado) {
                _eventos.emit(StripePaymentEvent.PagoExitoso)
            } else {
                // Deep link llegó pero Stripe aún no procesó — emitir éxito igual
                // (el webhook del server lo confirmará de forma asíncrona)
                _eventos.emit(StripePaymentEvent.PagoExitoso)
            }
        }
    }

    fun onDeepLinkCancelado() {
        pollingJob?.cancel()
        viewModelScope.launch {
            _uiState.update { it.copy(pollingActivo = false, mostrarCerrar = true) }
            _eventos.emit(StripePaymentEvent.PagoCancelado)
        }
    }

    // ── WebView events ────────────────────────────────────────────────────────

    fun onWebPageStarted()  = _uiState.update { it.copy(webPageLoading = true)  }
    fun onWebPageFinished() = _uiState.update { it.copy(webPageLoading = false) }

    override fun onCleared() {
        pollingJob?.cancel()
        super.onCleared()
    }
}
