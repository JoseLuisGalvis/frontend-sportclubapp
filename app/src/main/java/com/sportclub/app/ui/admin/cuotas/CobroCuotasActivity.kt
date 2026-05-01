package com.sportclub.app.ui.admin.cuotas

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.sportclub.app.R
import com.sportclub.app.data.db.entities.Cuota
import com.sportclub.app.utils.toast

/**
 * CobroCuotasActivity — refactorizada para Hilt.
 *
 * FIX: elimina la factory manual con SportClubDatabase + CuotaRepository.
 * Hilt inyecta el ViewModel automáticamente.
 */
@AndroidEntryPoint
class CobroCuotasActivity : AppCompatActivity() {

    // Hilt provee el ViewModel — sin factory manual
    private val viewModel: CobroCuotasViewModel by viewModels()

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: CuotasAdapter
    private lateinit var progressBar: ProgressBar
    private lateinit var spinnerMetodo: Spinner
    private lateinit var tvTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cobro_cuotas)

        recycler      = findViewById(R.id.recyclerCuotas)
        progressBar   = findViewById(R.id.progressBar)
        spinnerMetodo = findViewById(R.id.spinnerMetodoPago)
        tvTotal       = findViewById(R.id.tvTotalCuotas)

        findViewById<MaterialButton>(R.id.btnBack).setOnClickListener { finish() }

        val metodos = arrayOf("Efectivo","Tarjeta Débito","Tarjeta Crédito","Transferencia","MercadoPago")
        spinnerMetodo.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, metodos)

        adapter = CuotasAdapter { cuota, montoTotal ->
            confirmarPago(cuota, spinnerMetodo.selectedItem.toString(), montoTotal)
        }
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        findViewById<MaterialButton>(R.id.btnGenerarCuotas).setOnClickListener {
            mostrarDialogoGenerarCuotas()
        }
        findViewById<MaterialButton>(R.id.btnRefrescar).setOnClickListener {
            viewModel.cargarCuotas()
        }

        observeViewModel()
        viewModel.cargarCuotas()
    }

    private fun observeViewModel() {
        viewModel.cuotas.observe(this) { lista ->
            adapter.submitList(lista)
            val totalDeuda = lista.sumOf { it.monto }
            tvTotal.text = "${lista.size} cuotas impagas · $${String.format("%.0f", totalDeuda)}"
        }
        viewModel.loading.observe(this) {
            progressBar.visibility = if (it) View.VISIBLE else View.GONE
        }
        viewModel.mensaje.observe(this) { msg ->
            if (!msg.isNullOrBlank()) { toast(msg); viewModel.clearMensaje() }
        }
    }

    private fun confirmarPago(cuota: Cuota, metodo: String, montoTotal: Double) {
        val detalle = if (montoTotal > cuota.monto) {
            "Base: $${String.format("%.0f", cuota.monto)}\n" +
                    "Recargo: $${String.format("%.0f", montoTotal - cuota.monto)}\n" +
                    "Total: $${String.format("%.0f", montoTotal)}"
        } else "Total: $${String.format("%.0f", montoTotal)}"

        AlertDialog.Builder(this)
            .setTitle("Confirmar cobro")
            .setMessage("Cuota #${cuota.id} — Socio #${cuota.socioId}\nMétodo: $metodo\n\n$detalle")
            .setPositiveButton("Cobrar") { _, _ -> viewModel.marcarPagada(cuota.id, metodo) }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun mostrarDialogoGenerarCuotas() {
        val view    = layoutInflater.inflate(R.layout.dialog_generar_cuotas, null)
        val etMonto = view.findViewById<EditText>(R.id.etMonto)
        val etMes   = view.findViewById<EditText>(R.id.etMes)
        val etAnio  = view.findViewById<EditText>(R.id.etAnio)
        val cal     = java.util.Calendar.getInstance()
        etMonto.setText("10000")
        etMes.setText((cal.get(java.util.Calendar.MONTH) + 1).toString())
        etAnio.setText(cal.get(java.util.Calendar.YEAR).toString())

        AlertDialog.Builder(this)
            .setTitle("Generar cuotas mensuales")
            .setView(view)
            .setPositiveButton("Generar") { _, _ ->
                val monto = etMonto.text.toString().toDoubleOrNull() ?: 10000.0
                val mes   = etMes.text.toString().toIntOrNull() ?: return@setPositiveButton
                val anio  = etAnio.text.toString().toIntOrNull() ?: return@setPositiveButton
                viewModel.generarCuotasMensuales(monto, mes, anio)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
