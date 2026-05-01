package com.sportclub.app.ui.admin.cuotas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.sportclub.app.R
import com.sportclub.app.data.db.entities.Cuota
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.abs

class CuotasAdapter(
    private val onPagar: (Cuota, Double) -> Unit   // pasa montoTotal al callback
) : ListAdapter<Cuota, CuotasAdapter.VH>(DIFF) {

    private val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvId          = view.findViewById<TextView>(R.id.tvCuotaId)
        val tvSocio       = view.findViewById<TextView>(R.id.tvSocioId)
        val tvMonto       = view.findViewById<TextView>(R.id.tvMonto)
        val tvRecargo     = view.findViewById<TextView>(R.id.tvRecargo)
        val tvVencimiento = view.findViewById<TextView>(R.id.tvVencimiento)
        val tvEstado      = view.findViewById<TextView>(R.id.tvEstadoCuota)
        val tvTipo        = view.findViewById<TextView>(R.id.tvTipoCuota)
        val btnPagar      = view.findViewById<MaterialButton>(R.id.btnPagar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_cuota, parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item  = getItem(position)
        val ahora = System.currentTimeMillis()
        val vencida = item.estado == "Vencida" ||
                (item.estado == "Pendiente" && item.fechaVencimiento < ahora)

        // GAP 2 FIX: calcular recargo por mora (2% por día vencido)
        val recargo = if (vencida) {
            val diasVencidos = abs((ahora - item.fechaVencimiento) / (1000 * 60 * 60 * 24)).toInt()
            item.monto * diasVencidos * 0.02
        } else 0.0
        val montoTotal = item.monto + recargo

        holder.tvId.text          = "Cuota #${item.id}"
        holder.tvSocio.text       = "Socio #${item.socioId}"
        holder.tvTipo.text        = item.tipoCuota
        holder.tvVencimiento.text = "Vence: ${sdf.format(Date(item.fechaVencimiento))}"

        // Mostrar monto base + recargo si aplica
        if (recargo > 0) {
            holder.tvMonto.text   = "$${"%.0f".format(montoTotal)} (total)"
            holder.tvRecargo.text = "Base: $${"%.0f".format(item.monto)} + Recargo: $${"%.0f".format(recargo)}"
            holder.tvRecargo.visibility = View.VISIBLE
        } else {
            holder.tvMonto.text   = "$${"%.0f".format(item.monto)}"
            holder.tvRecargo.visibility = View.GONE
        }

        // Estado con color
        if (vencida) {
            holder.tvEstado.text = "VENCIDA"
            holder.tvEstado.setTextColor(
                ContextCompat.getColor(holder.itemView.context, android.R.color.holo_red_dark)
            )
        } else {
            holder.tvEstado.text = "Pendiente"
            holder.tvEstado.setTextColor(
                ContextCompat.getColor(holder.itemView.context, android.R.color.holo_orange_dark)
            )
        }

        holder.btnPagar.setOnClickListener { onPagar(item, montoTotal) }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Cuota>() {
            override fun areItemsTheSame(a: Cuota, b: Cuota) = a.id == b.id
            override fun areContentsTheSame(a: Cuota, b: Cuota) = a == b
        }
    }
}
