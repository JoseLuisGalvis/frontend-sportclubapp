package com.sportclub.app.ui.admin.crud

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText
import com.sportclub.app.R
import com.sportclub.app.data.db.entities.Usuario
import com.sportclub.app.utils.toast

/**
 * CrudAdminActivity — refactorizada para Hilt.
 *
 * FIX: elimina la factory manual con SportClubDatabase + AuthRepository
 * (clase huérfana). Hilt inyecta el ViewModel automáticamente via
 * @AndroidEntryPoint + @HiltViewModel en CrudAdminViewModel.
 *
 * Imports eliminados:
 *   - SportClubDatabase (infraestructura — no debe estar en la UI)
 *   - AuthRepository (clase huérfana reemplazada por IAuthRepository)
 *   - RepositoryImpls (causa del "Unresolved reference" en compilación)
 *   - ViewModelProvider.Factory (ya no se necesita factory manual)
 */
@AndroidEntryPoint
class CrudAdminActivity : AppCompatActivity() {

    // Hilt provee el ViewModel — sin factory manual
    private val viewModel: CrudAdminViewModel by viewModels()

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: AdminAdapter
    private lateinit var etBuscar: EditText
    private lateinit var tvTotal: TextView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crud_admin)

        recycler    = findViewById(R.id.recyclerAdmins)
        etBuscar    = findViewById(R.id.etBuscar)
        tvTotal     = findViewById(R.id.tvTotal)
        progressBar = findViewById(R.id.progressBar)

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnBack)
            .setOnClickListener { finish() }

        adapter = AdminAdapter(
            onEdit   = { usuario -> mostrarDialogoEditar(usuario) },
            onDelete = { usuario -> confirmarEliminar(usuario) }
        )
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        etBuscar.addTextChangedListener(object : android.text.TextWatcher {
            override fun afterTextChanged(s: android.text.Editable?) {
                adapter.filter(s?.toString() ?: "")
                tvTotal.text = "Total: ${adapter.itemCount} administradores"
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        findViewById<FloatingActionButton>(R.id.fabNuevoAdmin)
            .setOnClickListener { mostrarDialogoNuevo() }

        observeViewModel()
        viewModel.cargarAdministradores()
    }

    private fun observeViewModel() {
        viewModel.administradores.observe(this) { lista ->
            adapter.submitList(lista)
            tvTotal.text = "Total: ${lista.size} administradores"
        }
        viewModel.loading.observe(this) { loading ->
            progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
        viewModel.mensaje.observe(this) { msg ->
            if (!msg.isNullOrBlank()) { toast(msg); viewModel.clearMensaje() }
        }
    }

    private fun mostrarDialogoNuevo() {
        val view = layoutInflater.inflate(R.layout.dialog_admin_form, null)
        val etUser = view.findViewById<TextInputEditText>(R.id.etUsername)
        val etPass = view.findViewById<TextInputEditText>(R.id.etPassword)
        val etConf = view.findViewById<TextInputEditText>(R.id.etConfirmPassword)
        AlertDialog.Builder(this)
            .setTitle("Nuevo Administrador")
            .setView(view)
            .setPositiveButton("Registrar") { _, _ ->
                viewModel.crearAdministrador(
                    etUser.text.toString().trim(),
                    etPass.text.toString(),
                    etConf.text.toString()
                )
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun mostrarDialogoEditar(usuario: Usuario) {
        val view = layoutInflater.inflate(R.layout.dialog_admin_form, null)
        val etUser = view.findViewById<TextInputEditText>(R.id.etUsername)
        val etPass = view.findViewById<TextInputEditText>(R.id.etPassword)
        val etConf = view.findViewById<TextInputEditText>(R.id.etConfirmPassword)
        etUser.setText(usuario.username)
        view.findViewById<TextView>(R.id.tvPassHint)?.text = "Dejar en blanco para no cambiar"
        AlertDialog.Builder(this)
            .setTitle("Editar Administrador")
            .setView(view)
            .setPositiveButton("Guardar") { _, _ ->
                viewModel.actualizarAdministrador(
                    usuario.id,
                    etUser.text.toString().trim(),
                    etPass.text.toString().ifBlank { null },
                    etConf.text.toString().ifBlank { null }
                )
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun confirmarEliminar(usuario: Usuario) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar Administrador")
            .setMessage("¿Eliminar a '${usuario.username}'? Esta acción no se puede deshacer.")
            .setPositiveButton("Eliminar") { _, _ ->
                viewModel.eliminarAdministrador(usuario.id)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
