package com.sportclub.app.ui.dashboard

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sportclub.app.databinding.ActivityAdminDashboardBinding
import com.sportclub.app.ui.admin.carnets.GestionCarnetsActivity
import com.sportclub.app.ui.admin.crud.CrudAdminActivity
import com.sportclub.app.ui.admin.cuotas.CobroCuotasActivity
import com.sportclub.app.ui.admin.reportes.ReportesActivity

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupListeners()
    }

    private fun setupListeners() {
        binding.btnGestion.setOnClickListener {
            startActivity(Intent(this, CrudAdminActivity::class.java))
        }
        binding.btnCarnet.setOnClickListener {
            startActivity(Intent(this, GestionCarnetsActivity::class.java))
        }
        binding.btnCuotas.setOnClickListener {
            startActivity(Intent(this, CobroCuotasActivity::class.java))
        }
        binding.btnReportes.setOnClickListener {
            startActivity(Intent(this, ReportesActivity::class.java))
        }
        binding.btnCerrarSesion.setOnClickListener { finish() }
    }
}
