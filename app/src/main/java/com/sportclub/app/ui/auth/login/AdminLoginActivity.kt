package com.sportclub.app.ui.auth.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.sportclub.app.databinding.ActivityAdminLoginBinding
import com.sportclub.app.ui.dashboard.AdminDashboardActivity
import com.sportclub.app.utils.toast
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

/**
 * AdminLoginActivity — patched.
 *
 * Cambios:
 *   - @AndroidEntryPoint → Hilt inyecta el ViewModel
 *   - Eliminado ViewModelProvider.Factory inline
 *   - LiveData.observe() → StateFlow.collectLatest() + SharedFlow.collect()
 *   - LoginResult sealed class → LoginUiState + LoginEvent
 */
@AndroidEntryPoint
class AdminLoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminLoginBinding

    private val viewModel: AdminLoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupListeners()
        observeUiState()
        observeEventos()
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener { finish() }
        binding.btnCancelar.setOnClickListener { finish() }
        binding.btnLogin.setOnClickListener {
            viewModel.login(
                binding.etUsername.text.toString().trim(),
                binding.etPassword.text.toString()
            )
        }
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            viewModel.uiState.collectLatest { state ->
                binding.progressBar.visibility =
                    if (state.isLoading) View.VISIBLE else View.GONE
                binding.btnLogin.isEnabled = !state.isLoading
            }
        }
    }

    private fun observeEventos() {
        lifecycleScope.launch {
            viewModel.eventos.collect { evento ->
                when (evento) {
                    is LoginEvent.Success -> {
                        startActivity(Intent(this@AdminLoginActivity, AdminDashboardActivity::class.java))
                        finish()
                    }
                    is LoginEvent.ShowError -> toast(evento.message)
                }
            }
        }
    }
}
