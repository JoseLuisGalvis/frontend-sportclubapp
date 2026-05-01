package com.sportclub.app.ui.admin.crud

import androidx.lifecycle.*
import com.sportclub.app.data.db.entities.Usuario
import com.sportclub.app.data.repository.AdminRepository
import com.sportclub.app.domain.repository.IAuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * CrudAdminViewModel — refactorizado para Hilt.
 *
 * FIX: reemplaza AuthRepository (clase huérfana eliminada) por
 * IAuthRepository (interfaz del dominio), inyectada por Hilt.
 * Elimina la factory manual en CrudAdminActivity.
 */
@HiltViewModel
class CrudAdminViewModel @Inject constructor(
    private val adminRepo: AdminRepository,
    private val authRepo:  IAuthRepository
) : ViewModel() {

    private val _administradores = MutableLiveData<List<Usuario>>()
    val administradores: LiveData<List<Usuario>> = _administradores

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _mensaje = MutableLiveData<String?>()
    val mensaje: LiveData<String?> = _mensaje

    fun clearMensaje() { _mensaje.value = null }

    fun cargarAdministradores() {
        viewModelScope.launch {
            _loading.value = true
            _administradores.value = adminRepo.getAdministradores()
            _loading.value = false
        }
    }

    fun crearAdministrador(username: String, password: String, confirmPassword: String) {
        if (username.isBlank()) { _mensaje.value = "El usuario es obligatorio"; return }
        if (password.isBlank()) { _mensaje.value = "La contraseña es obligatoria"; return }
        if (password != confirmPassword) { _mensaje.value = "Las contraseñas no coinciden"; return }
        if (password.length < 6) { _mensaje.value = "Mínimo 6 caracteres"; return }
        viewModelScope.launch {
            _loading.value = true
            if (authRepo.usernameExists(username)) {
                _mensaje.value = "El usuario ya existe"
            } else {
                authRepo.insertUsuario(username, password, "Administrador")
                _mensaje.value = "Administrador creado exitosamente"
                cargarAdministradores()
            }
            _loading.value = false
        }
    }

    fun actualizarAdministrador(id: Int, username: String, password: String?, confirmPassword: String?) {
        if (username.isBlank()) { _mensaje.value = "El usuario es obligatorio"; return }
        if (!password.isNullOrBlank()) {
            if (password != confirmPassword) { _mensaje.value = "Las contraseñas no coinciden"; return }
            if (password.length < 6) { _mensaje.value = "Mínimo 6 caracteres"; return }
        }
        viewModelScope.launch {
            _loading.value = true
            val existe = adminRepo.usernameExisteExcluyendo(username, id)
            if (existe) {
                _mensaje.value = "Ese nombre de usuario ya está en uso"
            } else {
                adminRepo.actualizarAdministrador(id, username, password)
                _mensaje.value = "Administrador actualizado"
                cargarAdministradores()
            }
            _loading.value = false
        }
    }

    fun eliminarAdministrador(id: Int) {
        viewModelScope.launch {
            _loading.value = true
            val ok = adminRepo.eliminarAdministrador(id)
            _mensaje.value = if (ok) "Administrador eliminado" else "No se puede eliminar el único administrador"
            if (ok) cargarAdministradores()
            _loading.value = false
        }
    }
}
