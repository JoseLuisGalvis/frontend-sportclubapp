package com.sportclub.app.ui.loading

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.sportclub.app.R
import com.sportclub.app.data.db.SportClubDatabase
import com.sportclub.app.ui.main.MainActivity
import com.sportclub.app.utils.ThemeManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * LoadingActivity — Splash Screen.
 *
 * FIX ANR DEFINITIVO: warm-up SECUENCIAL.
 *
 * Problema anterior:
 *   CoroutineScope(Dispatchers.IO).launch { getDatabase() }  // paralelo
 *   Handler.postDelayed({ navigate() }, 2500L)                // no espera
 *
 *   Race condition: si Room tarda más de 2500ms (primer arranque con BCrypt
 *   cost 10), el Handler navega ANTES de que Room esté listo. Hilt entonces
 *   inicializa Room durante la construcción del ViewModel de RegisterSocioActivity
 *   → en el Main Thread → Skipped 125 frames + Davey 4099ms.
 *
 * Solución:
 *   lifecycleScope.launch con withContext(IO) garantiza que Room termine
 *   ANTES de navegar. El splash visual no se ve afectado porque el warm-up
 *   ocurre durante los 2500ms del splash, no después.
 *   Si Room termina antes del mínimo visual, delay() cubre el resto.
 */
class LoadingActivity : AppCompatActivity() {

    companion object {
        private const val SPLASH_MS = 2500L
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeManager.init(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_loading)

        val inicio = System.currentTimeMillis()

        // SECUENCIAL: primero Room, después navegación. Sin race condition.
        lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                SportClubDatabase.getDatabase(applicationContext)
            }
            // Respetar el mínimo visual del splash sin bloquear el Main Thread
            val transcurrido = System.currentTimeMillis() - inicio
            val restante = SPLASH_MS - transcurrido
            if (restante > 0) delay(restante)

            startActivity(Intent(this@LoadingActivity, MainActivity::class.java))
            finish()
        }
    }
}