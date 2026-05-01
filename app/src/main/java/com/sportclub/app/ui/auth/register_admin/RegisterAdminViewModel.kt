package com.sportclub.app.ui.auth.register_admin

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportclub.app.domain.repository.IAuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class RegisterAdminResult {
    object Idle    : RegisterAdminResult()
    object Loading : RegisterAdminResult()
    object Success : RegisterAdminResult()
    data class Error(val message: String) : RegisterAdminResult()
}

/**
 * RegisterAdminViewModel — refactorizado para Hilt.
 *
 * FIX: reemplaza AuthRepository (clase huérfana eliminada) por
 * IAuthRepository (interfaz del dominio), inyectada por Hilt.
 */
@HiltViewModel
class RegisterAdminViewModel @Inject constructor(
    private val repo: IAuthRepository
) : ViewModel() {

    private val _result = MutableLiveData<RegisterAdminResult>(RegisterAdminResult.Idle)
    val result: LiveData<RegisterAdminResult> = _result

    fun registrar(username: String, password: String, confirmPassword: String) {
        if (username.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            _result.value = RegisterAdminResult.Error("Todos los campos son obligatorios"); return
        }
        if (password != confirmPassword) {
            _result.value = RegisterAdminResult.Error("Las contraseñas no coinciden"); return
        }
        if (password.length < 6) {
            _result.value = RegisterAdminResult.Error("La contraseña debe tener al menos 6 caracteres"); return
        }
        viewModelScope.launch {
            _result.value = RegisterAdminResult.Loading
            if (repo.usernameExists(username)) {
                _result.value = RegisterAdminResult.Error("El nombre de usuario ya existe")
                return@launch
            }
            repo.insertUsuario(username, password, "Administrador")
            _result.value = RegisterAdminResult.Success
        }
    }
}
