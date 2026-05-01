package com.sportclub.app.ui.admin.carnets

import android.content.Intent
import android.os.Bundle
import android.os.Environment
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.sportclub.app.R
import com.sportclub.app.data.repository.SocioConPersona
import com.sportclub.app.utils.toast
import java.io.File

/**
 * GestionCarnetsActivity — refactorizada para Hilt.
 *
 * FIX: elimina la factory manual con SportClubDatabase + AdminRepository + CarnetPDFService.
 * Hilt inyecta el ViewModel automáticamente.
 */
@AndroidEntryPoint
class GestionCarnetsActivity : AppCompatActivity() {

    // Hilt provee el ViewModel — sin factory manual
    private val viewModel: GestionCarnetsViewModel by viewModels()

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: CarnetsAdapter
    private lateinit var progressBar: ProgressBar
    private lateinit var tvInfo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gestion_carnets)

        recycler    = findViewById(R.id.recyclerCarnets)
        progressBar = findViewById(R.id.progressBar)
        tvInfo      = findViewById(R.id.tvInfo)

        findViewById<MaterialButton>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<MaterialButton>(R.id.btnRefrescar).setOnClickListener { viewModel.cargarSocios() }

        adapter = CarnetsAdapter(
            onGenerarCarnet   = { socio -> confirmarGenerarCarnet(socio) },
            onMarcarEntregado = { socio -> confirmarMarcarEntregado(socio) }
        )
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        observeViewModel()
        viewModel.cargarSocios()
    }

    private fun observeViewModel() {
        viewModel.socios.observe(this) { lista ->
            adapter.submitList(lista)
            tvInfo.text = "${lista.size} socios con pago completado"
        }
        viewModel.loading.observe(this) {
            progressBar.visibility = if (it) View.VISIBLE else View.GONE
        }
        viewModel.mensaje.observe(this) { msg ->
            if (!msg.isNullOrBlank()) { toast(msg); viewModel.clearMensaje() }
        }
        viewModel.pdfGenerado.observe(this) { file ->
            file ?: return@observe
            mostrarOpcionesPDF(file)
            viewModel.clearPdf()
        }
    }

    private fun mostrarOpcionesPDF(file: File) {
        AlertDialog.Builder(this)
            .setTitle("Carnet generado")
            .setMessage("PDF: ${file.name}")
            .setPositiveButton("Ver") { _, _ -> abrirPDF(file) }
            .setNeutralButton("Descargar") { _, _ -> descargarPDF(file) }
            .setNegativeButton("Cerrar", null)
            .show()
    }

    private fun abrirPDF(file: File) {
        val uri = FileProvider.getUriForFile(this, "${packageName}.provider", file)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        runCatching { startActivity(Intent.createChooser(intent, "Abrir PDF con...")) }
            .onFailure { toast("No hay lector de PDF instalado.") }
    }

    private fun descargarPDF(file: File) {
        runCatching {
            val downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            val destino = File(downloads, file.name)
            file.copyTo(destino, overwrite = true)
            toast("Guardado en Descargas: ${file.name}")
        }.onFailure { toast("Error al descargar: ${it.message}") }
    }

    private fun confirmarGenerarCarnet(socio: SocioConPersona) {
        AlertDialog.Builder(this)
            .setTitle("Generar Carnet")
            .setMessage("¿Generar carnet PDF para ${socio.nombre} ${socio.apellido}?")
            .setPositiveButton("Generar") { _, _ -> viewModel.generarCarnet(socio) }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun confirmarMarcarEntregado(socio: SocioConPersona) {
        AlertDialog.Builder(this)
            .setTitle("Confirmar entrega")
            .setMessage("¿Carnet de ${socio.nombre} ${socio.apellido} (N° ${socio.nroSocio}) entregado?")
            .setPositiveButton("Confirmar") { _, _ -> viewModel.marcarCarnetEntregado(socio) }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
