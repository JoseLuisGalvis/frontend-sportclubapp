package com.sportclub.app.ui.admin.reportes

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.sportclub.app.R
import com.sportclub.app.utils.toast
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ReportesActivity : AppCompatActivity() {

    private val viewModel: ReportesViewModel by viewModels()

    private lateinit var spinner:     Spinner
    private lateinit var recycler:    RecyclerView
    private lateinit var adapter:     ReportesAdapter
    private lateinit var progressBar: ProgressBar
    private lateinit var tvTitulo:    TextView
    private lateinit var tvResumen:   TextView
    private var ultimoReporte = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reportes)

        spinner     = findViewById(R.id.spinnerTipoReporte)
        recycler    = findViewById(R.id.recyclerReportes)
        progressBar = findViewById(R.id.progressBar)
        tvTitulo    = findViewById(R.id.tvTituloReporte)
        tvResumen   = findViewById(R.id.tvResumen)

        findViewById<MaterialButton>(R.id.btnBack).setOnClickListener { finish() }

        val opciones = arrayOf(
            "Cuotas que vencen hoy",
            "Socios con deudas",
            "Socios al día",
            "Todos los socios"
        )
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opciones)
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position != ultimoReporte) {
                    adapter.submitList(emptyList())
                    tvResumen.text = "Cargando..."
                    ultimoReporte = position
                    cargarReporte(position)
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        adapter = ReportesAdapter()
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        observeViewModel()
    }

    private fun cargarReporte(position: Int) {
        when (position) {
            0 -> viewModel.cargarCuotasQueVencenHoy()
            1 -> viewModel.cargarSociosConDeudas()
            2 -> viewModel.cargarSociosAlDia()
            3 -> viewModel.cargarTodosLosSocios()
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->

                    // Loading
                    progressBar.visibility = if (state.loading) View.VISIBLE else View.GONE
                    if (state.loading) tvResumen.text = "Cargando..."

                    // Título
                    tvTitulo.text = state.titulo

                    // Filas
                    adapter.submitList(state.filas)
                    if (!state.loading) {
                        val label = spinner.selectedItem?.toString() ?: ""
                        tvResumen.text = if (state.filas.isEmpty()) "Sin resultados — $label"
                        else "${state.filas.size} registros — $label"
                    }

                    // Error
                    state.error?.let { toast(it) }
                }
            }
        }
    }
}
