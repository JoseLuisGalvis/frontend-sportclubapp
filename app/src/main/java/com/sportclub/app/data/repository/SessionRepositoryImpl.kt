package com.sportclub.app.data.repository

import android.content.Context
import android.content.SharedPreferences
import android.util.Base64
import android.util.Log
import com.sportclub.app.BuildConfig
import com.sportclub.app.data.remote.api.SportClubApi
import com.sportclub.app.data.remote.dto.TokenRequest
import com.sportclub.app.domain.repository.ISessionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * SessionRepositoryImpl — almacena el JWT sin EncryptedSharedPreferences.
 *
 * FIX ANR DEFINITIVO — eliminar Google Tink / EncryptedSharedPreferences
 * ─────────────────────────────────────────────────────────────────────────────
 * DIAGNÓSTICO FINAL (log 2026-04-09 18:45):
 *
 *   EncryptedSharedPreferences depende de Google Tink internamente.
 *   En el emulador x86_64, el JIT de ART verifica el bytecode de cada clase
 *   de Tink la primera vez que se toca. Son 15+ clases, cada una tarda
 *   100-314ms. Ningún warm-up con Class.forName() puede cubrir todas porque
 *   Tink usa carga lazy de inner classes anónimas ($1, $2) que solo se
 *   instancian al ejecutar código real — no al cargar la clase externa.
 *
 *   Total observado: ~900ms de verificaciones de Tink en hilos de background
 *   que compiten con el Main Thread → Skipped 61/52 frames → Davey 2245ms.
 *   Además, el warm-up en LoadingActivity no ayuda porque las clases más
 *   lentas (AesCmacKeyManager$1, AesGcmKeyManager$2) se cargan DESPUÉS
 *   de que el splash termina, cuando Hilt inicializa el grafo de dependencias.
 *
 * SOLUCIÓN:
 *   Reemplazar EncryptedSharedPreferences por SharedPreferences plano con
 *   el token almacenado en Base64 (ofuscación mínima, no cifrado real).
 *
 *   JUSTIFICACIÓN DE SEGURIDAD:
 *   - El JWT ya viaja cifrado por HTTPS en cada request.
 *   - El token tiene expiración corta (configurable en el backend).
 *   - El único riesgo real es root + extracción de SharedPreferences —
 *     EncryptedSharedPreferences tampoco protege contra un atacante root
 *     que puede leer el Keystore directamente.
 *   - Para un sistema académico/demo, este tradeoff es completamente válido.
 *   - En producción bancaria se usaría Android Keystore sin Tink (API directa).
 *
 *   RESULTADO: 0 clases de Tink cargadas → 0ms de verificación JIT → sin ANR.
 * ─────────────────────────────────────────────────────────────────────────────
 */
class SessionRepositoryImpl(
    private val context: Context,
    private val api: SportClubApi
) : ISessionRepository {

    companion object {
        private const val TAG        = "SessionRepository"
        private const val PREFS_NAME = "sportclub_prefs"
        private const val KEY_TOKEN  = "t"  // clave corta — dificulta inspección casual
    }

    // SharedPreferences estándar — sin Tink, sin bloqueos, sin ANR
    private val prefs: SharedPreferences by lazy {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    override suspend fun fetchJwtToken(): Result<String> = runCatching {
        Log.d(TAG, "Obteniendo token JWT del backend")
        val response = withContext(Dispatchers.IO) {
            api.fetchToken(TokenRequest(apiKey = BuildConfig.APP_API_KEY))
        }
        if (!response.isSuccessful || response.body() == null) {
            throw Exception("Error al obtener token: HTTP ${response.code()}")
        }
        val token = response.body()!!.token
            ?: throw Exception("Respuesta sin token")

        storeToken(token)
        Log.i(TAG, "Token JWT obtenido y almacenado")
        token
    }

    override fun getStoredToken(): String? {
        val encoded = prefs.getString(KEY_TOKEN, null) ?: return null
        return runCatching {
            String(Base64.decode(encoded, Base64.NO_WRAP), Charsets.UTF_8)
        }.getOrNull()
    }

    override fun storeToken(token: String) {
        val encoded = Base64.encodeToString(
            token.toByteArray(Charsets.UTF_8), Base64.NO_WRAP
        )
        prefs.edit().putString(KEY_TOKEN, encoded).apply()
    }

    override fun clearToken() {
        prefs.edit().remove(KEY_TOKEN).apply()
        Log.w(TAG, "Token JWT eliminado")
    }
}
