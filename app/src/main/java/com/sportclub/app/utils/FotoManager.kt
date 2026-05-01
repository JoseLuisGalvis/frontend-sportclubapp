package com.sportclub.app.utils

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.content.Context
import androidx.core.content.FileProvider
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * FotoManager — encapsula toda la lógica de captura y procesamiento de fotos.
 *
 * Problema resuelto: procesarFoto() y escalarBitmap() estaban duplicadas
 * idénticamente en RegisterSocioActivity y RegisterNoSocioActivity.
 *
 * Principios: DRY, SRP — una sola clase, una sola responsabilidad.
 * Uso: instanciar en cada Activity que necesite manejo de fotos.
 */
class FotoManager(val context: Context) {

    companion object {
        private const val MAX_DIM      = 400
        private const val JPEG_QUALITY = 85
    }

    /** Archivo temporal para la cámara — guardado aquí para sobrevivir el launcher */
    var archivoCamaraTemp: File? = null
        private set

    // ─────────────────────────────────────────────────────────────────────────
    // crearUriCamara
    // Crea un archivo temporal en cache y devuelve su URI para el launcher.
    // ─────────────────────────────────────────────────────────────────────────
    fun crearUriCamara(prefijo: String = "foto"): Uri? {
        return runCatching {
            val archivo = File(context.cacheDir, "${prefijo}_${System.currentTimeMillis()}.jpg")
            archivoCamaraTemp = archivo
            FileProvider.getUriForFile(context, "${context.packageName}.provider", archivo)
        }.getOrNull()
    }

    // ─────────────────────────────────────────────────────────────────────────
    // procesarDesdeArchivo
    // Lee el bitmap del archivo temporal de cámara y lo procesa.
    // ─────────────────────────────────────────────────────────────────────────
    fun procesarDesdeArchivo(): ByteArray? {
        val archivo = archivoCamaraTemp ?: return null
        return runCatching {
            val bmp = BitmapFactory.decodeFile(archivo.absolutePath)
            procesarBitmap(bmp)
        }.getOrNull()
    }

    // ─────────────────────────────────────────────────────────────────────────
    // procesarDesdeUri
    // Lee el bitmap desde la URI de galería y lo procesa.
    // ─────────────────────────────────────────────────────────────────────────
    fun procesarDesdeUri(uri: Uri): ByteArray? {
        return runCatching {
            val stream = context.contentResolver.openInputStream(uri)
            val bmp    = BitmapFactory.decodeStream(stream)
            procesarBitmap(bmp)
        }.getOrNull()
    }

    // ─────────────────────────────────────────────────────────────────────────
    // procesarBitmap — escala + comprime → ByteArray listo para Room
    // ─────────────────────────────────────────────────────────────────────────
    fun procesarBitmap(bmp: Bitmap): ByteArray {
        val escalado = escalar(bmp, MAX_DIM)
        val stream   = ByteArrayOutputStream()
        escalado.compress(Bitmap.CompressFormat.JPEG, JPEG_QUALITY, stream)
        return stream.toByteArray()
    }

    // ─────────────────────────────────────────────────────────────────────────
    // escalar — mantiene relación de aspecto, nunca agranda
    // ─────────────────────────────────────────────────────────────────────────
    fun escalar(bmp: Bitmap, maxDim: Int): Bitmap {
        val w = bmp.width
        val h = bmp.height
        if (w <= maxDim && h <= maxDim) return bmp
        val factor = maxDim.toFloat() / maxOf(w, h)
        return Bitmap.createScaledBitmap(bmp, (w * factor).toInt(), (h * factor).toInt(), true)
    }
}