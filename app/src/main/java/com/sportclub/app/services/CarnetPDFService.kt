package com.sportclub.app.services

import android.content.Context
import android.graphics.*
import android.graphics.pdf.PdfDocument
import android.os.Environment
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import com.google.zxing.common.BitMatrix
import com.sportclub.app.data.repository.SocioConPersona
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

class CarnetPDFService(private val context: Context) {

    private val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val carpetaCarnets: File get() {
        val dir = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "Carnets")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun generarCarnet(socio: SocioConPersona): Result<File> = runCatching {
        val pageWidth  = 595   // A6 landscape aprox (mm -> points)
        val pageHeight = 420

        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, 1).create()
        val page = document.startPage(pageInfo)
        val canvas = page.canvas

        // ── Fondo ─────────────────────────────────────────────────────────
        val bgPaint = Paint().apply { color = Color.WHITE }
        canvas.drawRect(0f, 0f, pageWidth.toFloat(), pageHeight.toFloat(), bgPaint)

        // ── Header azul ───────────────────────────────────────────────────
        val headerPaint = Paint().apply { color = Color.rgb(0, 31, 91) }
        canvas.drawRect(0f, 0f, pageWidth.toFloat(), 70f, headerPaint)

        val titlePaint = Paint().apply {
            color = Color.WHITE
            textSize = 22f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            isAntiAlias = true
        }
        canvas.drawText("CLUB DEPORTIVO G5", 20f, 35f, titlePaint)

        val subtitlePaint = Paint().apply {
            color = Color.rgb(180, 210, 255)
            textSize = 14f
            isAntiAlias = true
        }
        canvas.drawText("CARNET DE SOCIO", 20f, 58f, subtitlePaint)

        // ── Foto socio ────────────────────────────────────────────────────
        val fotoRect = RectF(20f, 90f, 160f, 230f)
        val fotoFramePaint = Paint().apply {
            color = Color.rgb(220, 230, 255)
            style = Paint.Style.FILL
        }
        canvas.drawRoundRect(fotoRect, 8f, 8f, fotoFramePaint)

        if (socio.fotoCarnet != null) {
            val bmp = BitmapFactory.decodeByteArray(socio.fotoCarnet, 0, socio.fotoCarnet.size)
            if (bmp != null) {
                canvas.drawBitmap(Bitmap.createScaledBitmap(bmp, 140, 140, true), 20f, 90f, null)
            }
        } else {
            val noFotoPaint = Paint().apply {
                color = Color.rgb(100, 120, 180)
                textSize = 11f
                textAlign = Paint.Align.CENTER
                isAntiAlias = true
            }
            canvas.drawText("SIN FOTO", 90f, 165f, noFotoPaint)
        }

        // ── Datos del socio ───────────────────────────────────────────────
        val labelPaint = Paint().apply {
            color = Color.rgb(80, 80, 80)
            textSize = 11f
            isAntiAlias = true
        }
        val valuePaint = Paint().apply {
            color = Color.rgb(20, 20, 20)
            textSize = 13f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            isAntiAlias = true
        }
        val startX = 175f
        var y = 105f
        val lineH = 32f

        mapOf(
            "N° Socio" to socio.nroSocio.toString(),
            "Nombre"   to "${socio.nombre} ${socio.apellido}",
            "DNI"      to socio.dni,
            "Estado"   to socio.estadoPago,
            "Emitido"  to sdf.format(Date())
        ).forEach { (label, value) ->
            canvas.drawText(label, startX, y, labelPaint)
            canvas.drawText(value, startX, y + 14f, valuePaint)
            y += lineH
        }

        // ── Código de carnet ──────────────────────────────────────────────
        val codigoCarnet = if (!socio.carnet.isNullOrEmpty()) socio.carnet
        else "SCG5-${"%06d".format(socio.nroSocio)}"

        // QR Code
        val qrBitmap = generarQR(codigoCarnet, 120)
        if (qrBitmap != null) {
            canvas.drawBitmap(qrBitmap, 420f, 90f, null)
        }

        val codePaint = Paint().apply {
            color = Color.rgb(50, 50, 50)
            textSize = 10f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
        canvas.drawText(codigoCarnet, 480f, 225f, codePaint)

        // Código de barras
        val barBitmap = generarCodigoBarras(codigoCarnet, 155, 45)
        if (barBitmap != null) {
            canvas.drawBitmap(barBitmap, 420f, 245f, null)
        }

        // ── Footer ────────────────────────────────────────────────────────
        val footerPaint = Paint().apply { color = Color.rgb(240, 243, 255) }
        canvas.drawRect(0f, 380f, pageWidth.toFloat(), pageHeight.toFloat(), footerPaint)

        val footerTextPaint = Paint().apply {
            color = Color.rgb(80, 90, 140)
            textSize = 10f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
        canvas.drawText("• Este carnet es personal e intransferible •", pageWidth / 2f, 400f, footerTextPaint)

        document.finishPage(page)

        // ── Guardar ───────────────────────────────────────────────────────
        val fileName = "Carnet_${socio.nroSocio}_${System.currentTimeMillis()}.pdf"
        val file = File(carpetaCarnets, fileName)
        FileOutputStream(file).use { document.writeTo(it) }
        document.close()
        file
    }

    private fun generarQR(data: String, size: Int): Bitmap? = runCatching {
        val matrix: BitMatrix = MultiFormatWriter().encode(data, BarcodeFormat.QR_CODE, size, size)
        val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.RGB_565)
        for (x in 0 until size) for (y in 0 until size)
            bmp.setPixel(x, y, if (matrix[x, y]) Color.BLACK else Color.WHITE)
        bmp
    }.getOrNull()

    private fun generarCodigoBarras(data: String, width: Int, height: Int): Bitmap? = runCatching {
        val matrix: BitMatrix = MultiFormatWriter().encode(data, BarcodeFormat.CODE_128, width, height)
        val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565)
        for (x in 0 until width) for (y in 0 until height)
            bmp.setPixel(x, y, if (matrix[x, y]) Color.BLACK else Color.WHITE)
        bmp
    }.getOrNull()

    fun listarCarnets(): List<File> =
        carpetaCarnets.listFiles { f -> f.name.endsWith(".pdf") }
            ?.sortedByDescending { it.lastModified() } ?: emptyList()
}

// AppLogger integration — added as extension function to avoid modifying the class structure
fun CarnetPDFService.logGeneracion(nroSocio: Int, file: java.io.File) {
    com.sportclub.app.utils.AppLogger.info("Carnet generado — Socio #$nroSocio — Archivo: ${file.name}")
}
fun CarnetPDFService.logError(nroSocio: Int, error: Throwable) {
    com.sportclub.app.utils.AppLogger.error("Error generando carnet Socio #$nroSocio", error)
}
