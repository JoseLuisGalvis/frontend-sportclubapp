package com.sportclub.app.ui.admin.cuotas

import androidx.lifecycle.*
import com.sportclub.app.data.db.entities.Cuota
import com.sportclub.app.data.repository.CuotaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

/**
 * CobroCuotasViewModel — refactorizado para Hilt.
 *
 * FIX: agrega @HiltViewModel + @Inject constructor.
 * Hilt inyecta CuotaRepository (ya tiene @Inject constructor).
 */
@HiltViewModel
class CobroCuotasViewModel @Inject constructor(
    private val repo: CuotaRepository
) : ViewModel() {

    private val _cuotas  = MutableLiveData<List<Cuota>>()
    val cuotas: LiveData<List<Cuota>> = _cuotas

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _mensaje = MutableLiveData<String?>()
    val mensaje: LiveData<String?> = _mensaje

    fun clearMensaje() { _mensaje.value = null }

    fun cargarCuotas() {
        viewModelScope.launch {
            _loading.value = true
            _cuotas.value = repo.getImpagas()
            _loading.value = false
        }
    }

    fun marcarPagada(cuotaId: Int, metodoPago: String) {
        viewModelScope.launch {
            _loading.value = true
            repo.marcarPagada(cuotaId, metodoPago)
            _mensaje.value = "✅ Cuota marcada como pagada"
            cargarCuotas()
        }
    }

    fun generarCuotasMensuales(monto: Double, mes: Int, anio: Int) {
        viewModelScope.launch {
            _loading.value = true
            val cal = Calendar.getInstance().apply {
                set(Calendar.MONTH, mes - 1)
                set(Calendar.YEAR, anio)
            }
            val generadas = repo.generarCuotasMensuales(monto, cal)
            _mensaje.value = "✅ $generadas cuotas generadas para $mes/$anio"
            cargarCuotas()
        }
    }
}
