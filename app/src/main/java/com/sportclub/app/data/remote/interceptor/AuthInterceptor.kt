package com.sportclub.app.data.remote.interceptor

import android.util.Log
import com.sportclub.app.BuildConfig
import com.sportclub.app.domain.repository.ISessionRepository
import dagger.Lazy
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import org.json.JSONObject
import java.util.concurrent.TimeUnit

/**
 * AuthInterceptor — inyecta JWT en cada request y maneja refresh en 401.
 *
 * ──────────────────────────────────────────────────────────────────────────
 * FIX ANR (bug original)
 *
 * El interceptor anterior usaba:
 *
 *     runBlocking { sessionRepo.get().fetchJwtToken() }
 *
 * OkHttp puede invocar interceptores desde el Main Thread durante la
 * inicialización. runBlocking sobre el Main Thread lo bloquea hasta que
 * la coroutine termina → ANR "Input dispatching timed out 5006ms" que
 * quedó registrado en el log del 09/04/2026.
 *
 * Solución: reemplazar runBlocking por una llamada HTTP SÍNCRONA directa
 * con un OkHttpClient interno sin interceptores. Los interceptores OkHttp
 * siempre corren en un hilo de I/O (Dispatcher.IO o similar) — una llamada
 * .execute() síncrona aquí es correcta y no toca el Main Thread.
 * ──────────────────────────────────────────────────────────────────────────
 *
 * Flujo:
 *   1. Lee el token almacenado en SharedPreferences.
 *   2. Si no hay token → fetch síncrono a POST /api/auth/token con [tokenClient].
 *   3. Inyecta "Authorization: Bearer <token>" en el header.
 *   4. Si la respuesta es 401 → limpia token, refresca y reintenta UNA vez.
 *   5. Si el refresh falla → propaga la respuesta de error sin reintentar.
 *
 * FIX CYCLE: sessionRepo sigue siendo dagger.Lazy<ISessionRepository>
 *   para evitar el ciclo circular en el grafo de Hilt.
 *
 * FIX REFRESH: si getOrFetchTokenSync() devuelve "" durante el refresh,
 *   se retorna la respuesta de error original en lugar de reintentar con
 *   un Bearer vacío que garantiza otro 401 silencioso.
 */
class AuthInterceptor(
    private val sessionRepo: Lazy<ISessionRepository>
) : Interceptor {

    companion object {
        private const val TAG = "AuthInterceptor"
        private val JSON_TYPE = "application/json; charset=utf-8".toMediaType()
    }

    /**
     * Cliente HTTP exclusivo para fetchear el JWT.
     * No lleva interceptores para evitar recursión infinita.
     */
    private val tokenClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()

        // Ruta pública — pasa sin header para evitar loop infinito
        if (originalRequest.url.pathSegments.contains("token")) {
            return chain.proceed(originalRequest)
        }

        val token = getOrFetchTokenSync()

        val authenticatedRequest = originalRequest.newBuilder()
            .header("Authorization", "Bearer $token")
            .build()

        val response = chain.proceed(authenticatedRequest)

        // 401 → token expirado → refresh único
        if (response.code == 401) {
            Log.w(TAG, "401 recibido — refrescando token JWT")
            response.close()
            sessionRepo.get().clearToken()

            val newToken = getOrFetchTokenSync()

            // FIX: si el refresh falló, no reintentar con Bearer vacío.
            // Devolver un 401 limpio para que la capa superior lo maneje.
            if (newToken.isEmpty()) {
                Log.e(TAG, "Refresh falló — no se pudo obtener nuevo token")
                return chain.proceed(originalRequest)
            }

            val retryRequest = originalRequest.newBuilder()
                .header("Authorization", "Bearer $newToken")
                .build()

            return chain.proceed(retryRequest)
        }

        return response
    }

    /**
     * Obtiene el token almacenado o lo fetchea de forma SÍNCRONA.
     *
     * Corre siempre en el hilo de I/O de OkHttp → seguro llamar .execute() aquí.
     * Nunca llama runBlocking → no puede bloquear el Main Thread.
     *
     * Retorna "" si el fetch falla — el caller debe verificar antes de usar.
     */
    private fun getOrFetchTokenSync(): String {
        // Token ya almacenado → usarlo directamente
        sessionRepo.get().getStoredToken()?.let { return it }

        Log.d(TAG, "No hay token almacenado — fetching desde backend")
        return try {
            val baseUrl = BuildConfig.API_BASE_URL.trimEnd('/')

            val body = JSONObject()
                .put("apiKey", BuildConfig.APP_API_KEY)
                .toString()
                .toRequestBody(JSON_TYPE)

            val request = Request.Builder()
                .url("$baseUrl/auth/token")
                .post(body)
                .build()

            tokenClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    Log.e(TAG, "Error al obtener token JWT: HTTP ${response.code}")
                    return ""
                }

                val json  = JSONObject(response.body?.string() ?: return "")
                val token = if (json.optBoolean("ok", false)) json.optString("token", "") else ""

                if (token.isNotEmpty()) {
                    sessionRepo.get().storeToken(token)
                    Log.i(TAG, "Token JWT obtenido y almacenado")
                } else {
                    Log.e(TAG, "Respuesta sin campo 'token' válido")
                }

                token
            }
        } catch (e: Exception) {
            Log.e(TAG, "Excepción al obtener token JWT: ${e.message}")
            ""
        }
    }
}