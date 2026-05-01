package com.sportclub.app.ui.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportclub.app.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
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

data class LoginUiState(
    val isLoading: Boolean = false
)

// ─── Eventos únicos ───────────────────────────────────────────────────────────

sealed class LoginEvent {
    data class Success(val rol: String) : LoginEvent()
    data class ShowError(val message: String) : LoginEvent()
}

/**
 * AdminLoginViewModel — refactorizado.
 *
 * Cambios:
 *   - LiveData → StateFlow + SharedFlow (consistencia MAD en toda la app)
 *   - @HiltViewModel: sin factory inline → FIX C-05
 *   - Depende de LoginUseCase → FIX C-02
 *   - Sin validaciones manuales → PersonaValidator en el UseCase
 */
@HiltViewModel
class AdminLoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _eventos = MutableSharedFlow<LoginEvent>()
    val eventos: SharedFlow<LoginEvent> = _eventos.asSharedFlow()

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val output = loginUseCase(username, password)

            when (output) {
                is LoginUseCase.Output.Success ->
                    _eventos.emit(LoginEvent.Success(output.rol))
                is LoginUseCase.Output.Failure ->
                    _eventos.emit(LoginEvent.ShowError(output.error.message))
            }

            _uiState.update { it.copy(isLoading = false) }
        }
    }
}
