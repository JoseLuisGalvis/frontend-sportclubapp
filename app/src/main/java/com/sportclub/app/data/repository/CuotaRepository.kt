package com.sportclub.app.data.repository

import com.sportclub.app.data.db.dao.CuotaDao
import com.sportclub.app.data.db.dao.PagoDao
import com.sportclub.app.data.db.entities.Cuota
import com.sportclub.app.data.db.entities.Pago
import java.util.*
import javax.inject.Inject

class CuotaRepository @Inject constructor(
    private val cuotaDao: CuotaDao,
    private val pagoDao: PagoDao
) {

    suspend fun getImpagas(): List<Cuota> {
        actualizarVencidas()
        return cuotaDao.getImpagas()
    }

    suspend fun getPendientes(): List<Cuota> = cuotaDao.getPendientes()

    suspend fun getVencidas(): List<Cuota> {
        actualizarVencidas()
        return cuotaDao.getVencidas(System.currentTimeMillis())
    }

    suspend fun getQueVencenHoy(): List<Cuota> {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val inicio = cal.timeInMillis
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        val fin = cal.timeInMillis
        return cuotaDao.getQueVencenHoy(inicio, fin)
    }

    suspend fun getBySocio(socioId: Int): List<Cuota> = cuotaDao.getBySocio(socioId)

    suspend fun marcarPagada(cuotaId: Int, metodoPago: String) {
        cuotaDao.marcarPagada(cuotaId, metodoPago)
        val cuota = cuotaDao.getById(cuotaId) ?: return
        pagoDao.insert(
            Pago(
                monto = cuota.monto,
                metodoPago = metodoPago,
                cuotaId = cuotaId,
                socioId = cuota.socioId,
                numeroComprobante = "PAGO-${System.currentTimeMillis()}-${cuota.socioId}"
            )
        )
    }

    suspend fun generarCuotasMensuales(monto: Double, mesAnio: Calendar): Int {
        // Solo genera para socios que no tengan cuota en ese mes/año
        val mes = mesAnio.get(Calendar.MONTH)
        val anio = mesAnio.get(Calendar.YEAR)
        mesAnio.set(Calendar.DAY_OF_MONTH, 10)
        mesAnio.set(Calendar.HOUR_OF_DAY, 0)
        mesAnio.set(Calendar.MINUTE, 0)
        mesAnio.set(Calendar.SECOND, 0)
        val vencimiento = mesAnio.timeInMillis

        val todasLasCuotas = cuotaDao.getAll()
        val cuotasDelMes = todasLasCuotas.filter { c ->
            val cal = Calendar.getInstance().apply { timeInMillis = c.fechaVencimiento }
            cal.get(Calendar.MONTH) == mes && cal.get(Calendar.YEAR) == anio
        }.map { it.socioId }.toSet()

        return monto.let { m ->
            var generadas = 0
            // Socios con IDs únicos sin cuota ese mes
            val socioIdsSinCuota = todasLasCuotas.map { it.socioId }.toSet()
                .filter { it !in cuotasDelMes }
            socioIdsSinCuota.forEach { socioId ->
                cuotaDao.insert(
                    Cuota(
                        socioId = socioId,
                        monto = m,
                        fechaVencimiento = vencimiento,
                        tipoCuota = "Mensual",
                        estado = "Pendiente"
                    )
                )
                generadas++
            }
            generadas
        }
    }

    private suspend fun actualizarVencidas() {
        cuotaDao.actualizarVencidas(System.currentTimeMillis())
    }
}
