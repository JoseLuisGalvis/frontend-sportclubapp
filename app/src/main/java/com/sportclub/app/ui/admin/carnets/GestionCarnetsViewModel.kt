package com.sportclub.app.ui.admin.carnets

import androidx.lifecycle.*
import com.sportclub.app.data.repository.AdminRepository
import com.sportclub.app.data.repository.SocioConPersona
import com.sportclub.app.services.CarnetPDFService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject

/**
 * GestionCarnetsViewModel — refactorizado para Hilt.
 *
 * FIX ANR: withContext(Dispatchers.IO) en generarCarnet().
 *
 * Problema anterior:
 *   viewModelScope.launch {          ← Dispatchers.Main (default)
 *       pdfService.generarCarnet()   ← sin withContext → Main Thread
 *   }
 *
 *   CarnetPDFService.generarCarnet() realiza en el Main Thread:
 *     - BitmapFactory.decodeByteArray()  (descompresión JPEG)
 *     - Bitmap.createScaledBitmap()      (escalado)
 *     - MultiFormatWriter().encode() x2  (QR + CODE_128, CPU intensivo ZXing)
 *     - PdfDocument canvas drawing
 *     - FileOutputStream.write()         (I/O de disco)
 *   Total estimado: 200-2000ms según tamaño de foto y velocidad del dispositivo.
 *   En emulador → ANR garantizado en la pantalla de Gestión de Carnets.
 *
 * Solución: withContext(Dispatchers.IO) mueve todo el trabajo pesado al
 * thread pool de IO. El Main Thread solo actualiza LiveData con el resultado.
 */
@HiltViewModel
class GestionCarnetsViewModel @Inject constructor(
    private val adminRepo:  AdminRepository,
    private val pdfService: CarnetPDFService
) : ViewModel() {

    private val _socios  = MutableLiveData<List<SocioConPersona>>()
    val socios: LiveData<List<SocioConPersona>> = _socios

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _mensaje = MutableLiveData<String?>()
    val mensaje: LiveData<String?> = _mensaje

    private val _pdfGenerado = MutableLiveData<File?>()
    val pdfGenerado: LiveData<File?> = _pdfGenerado

    fun clearMensaje() { _mensaje.value = null }
    fun clearPdf()     { _pdfGenerado.value = null }

    fun cargarSocios() {
        viewModelScope.launch {
            _loading.value = true
            _socios.value = adminRepo.getSociosConPagoCompletado()
            _loading.value = false
        }
    }

    fun generarCarnet(socio: SocioConPersona) {
        viewModelScope.launch {
            _loading.value = true
            val codigoCarnet = socio.carnet ?: "SCG5-${"${socio.nroSocio}".padStart(6, '0')}"
            val socioConCodigo = socio.copy(carnet = codigoCarnet)

            // FIX ANR: generarCarnet() es CPU + I/O intensivo → Dispatchers.IO
            val resultado = withContext(Dispatchers.IO) {
                pdfService.generarCarnet(socioConCodigo)
            }

            resultado
                .onSuccess { file ->
                    adminRepo.marcarCarnetEntregado(socio.nroSocio, codigoCarnet)
                    _mensaje.value = "✅ Carnet generado: ${file.name}"
                    _pdfGenerado.value = file
                    cargarSocios()
                }
                .onFailure { e ->
                    _mensaje.value = "❌ Error al generar: ${e.message}"
                }
            _loading.value = false
        }
    }

    fun marcarCarnetEntregado(socio: SocioConPersona) {
        viewModelScope.launch {
            _loading.value = true
            val codigo = socio.carnet ?: "SCG5-${"${socio.nroSocio}".padStart(6, '0')}"
            adminRepo.marcarCarnetEntregado(socio.nroSocio, codigo)
            _mensaje.value = "Carnet marcado como entregado"
            cargarSocios()
            _loading.value = false
        }
    }
}
