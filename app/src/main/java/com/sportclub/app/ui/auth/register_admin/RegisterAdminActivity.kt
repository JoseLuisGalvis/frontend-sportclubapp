package com.sportclub.app.ui.auth.register_admin

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import com.sportclub.app.databinding.ActivityRegisterAdminBinding
import com.sportclub.app.utils.toast

/**
 * RegisterAdminActivity — refactorizada para Hilt.
 *
 * FIX: elimina la factory manual con SportClubDatabase + AuthRepository
 * (clase huérfana). Hilt inyecta el ViewModel automáticamente.
 */
@AndroidEntryPoint
class RegisterAdminActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterAdminBinding

    // Hilt provee el ViewModel — sin factory manual
    private val viewModel: RegisterAdminViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Registro Administrador"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        binding.btnRegistrar.setOnClickListener {
            viewModel.registrar(
                binding.etUsername.text.toString().trim(),
                binding.etPassword.text.toString(),
                binding.etConfirmPassword.text.toString()
            )
        }
        binding.btnCancelar.setOnClickListener { finish() }
    }

    private fun observeViewModel() {
        viewModel.result.observe(this) { result ->
            when (result) {
                is RegisterAdminResult.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.btnRegistrar.isEnabled = false
                }
                is RegisterAdminResult.Success -> {
                    binding.progressBar.visibility = View.GONE
                    toast("Administrador registrado exitosamente")
                    finish()
                }
                is RegisterAdminResult.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnRegistrar.isEnabled = true
                    toast(result.message)
                }
                is RegisterAdminResult.Idle -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnRegistrar.isEnabled = true
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}