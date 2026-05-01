package com.sportclub.app.ui.admin.reportes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportclub.app.data.repository.AdminRepository
import com.sportclub.app.data.repository.CuotaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

data class ReporteRow(val col1: String, val col2: String, val col3: String, val col4: String = "")

data class ReportesUiState(
    val filas:   List<ReporteRow> = emptyList(),
    val titulo:  String           = "Seleccione un reporte",
    val loading: Boolean          = false,
    val error:   String?          = null
)

/**
 * ReportesViewModel — migrado de LiveData a StateFlow.
 * @HiltViewModel — inyectado, sin factory inline.
 *
 * Nota: AdminRepository y CuotaRepository son repos de admin/cuotas
 * que no tienen flujo de pago — acceso directo aceptable en esta capa.
 * Para un sistema mayor se extraerían IAdminRepository e ICuotaRepository.
 */
@HiltViewModel
class ReportesViewModel @Inject constructor(
    private val adminRepo: AdminRepository,
    private val cuotaRepo: CuotaRepository
) : ViewModel() {

    private val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    private val _uiState = MutableStateFlow(ReportesUiState())
    val uiState: StateFlow<ReportesUiState> = _uiState.asStateFlow()

    fun cargarCuotasQueVencenHoy() = cargar("Cuotas que vencen HOY") {
        cuotaRepo.getQueVencenHoy().map { c ->
            ReporteRow(
                col1 = "Cuota #${c.id}",
                col2 = "Socio #${c.socioId}",
                col3 = sdf.format(Date(c.fechaVencimiento)),
                col4 = "\$${"%.0f".format(c.monto)}"
            )
        }
    }

    fun cargarSociosConDeudas() = cargar("Socios con deudas") {
        val socios         = adminRepo.getAllSociosConPersona()
        val cuotasVencidas = cuotaRepo.getVencidas()
        socios
            .filter { socio -> cuotasVencidas.any { it.socioId == socio.nroSocio } }
            .map { s ->
                val deuda = cuotasVencidas.filter { it.socioId == s.nroSocio }.sumOf { it.monto }
                val count = cuotasVencidas.count  { it.socioId == s.nroSocio }
                ReporteRow("${s.nombre} ${s.apellido}", s.dni,
                    "$count cuotas vencidas", "Deuda: \$${"%.0f".format(deuda)}")
            }
    }

    fun cargarSociosAlDia() = cargar("Socios al día") {
        val socios  = adminRepo.getSociosConPagoCompletado()
        val morosos = cuotaRepo.getVencidas().map { it.socioId }.toSet()
        socios.filter { it.nroSocio !in morosos }.map { s ->
            ReporteRow("${s.nombre} ${s.apellido}", s.dni,
                s.estadoPago, if (s.habilitado) "Habilitado" else "Deshabilitado")
        }
    }

    fun cargarTodosLosSocios() = cargar("Todos los socios") {
        adminRepo.getAllSociosConPersona().map { s ->
            ReporteRow("#${s.nroSocio} ${s.nombre} ${s.apellido}",
                s.dni, s.estadoPago, if (s.habilitado) "Habilitado" else "Deshabilitado")
        }
    }

    private fun cargar(titulo: String, block: suspend () -> List<ReporteRow>) {
        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, titulo = titulo, error = null) }
            runCatching { block() }
                .onSuccess { filas -> _uiState.update { it.copy(filas = filas, loading = false) } }
                .onFailure { e    -> _uiState.update { it.copy(error = e.message, loading = false) } }
        }
    }
}
