package com.sportclub.app.ui.admin.carnets

import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import com.sportclub.app.R
import com.sportclub.app.data.repository.SocioConPersona

class CarnetsAdapter(
    private val onGenerarCarnet: (SocioConPersona) -> Unit,
    private val onMarcarEntregado: (SocioConPersona) -> Unit
) : ListAdapter<SocioConPersona, CarnetsAdapter.VH>(DIFF) {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvNroSocio  = view.findViewById<TextView>(R.id.tvNroSocio)
        val tvNombre    = view.findViewById<TextView>(R.id.tvNombre)
        val tvDni       = view.findViewById<TextView>(R.id.tvDni)
        val tvEstado    = view.findViewById<TextView>(R.id.tvEstadoPago)
        val chipEntrega = view.findViewById<Chip>(R.id.chipEntregado)
        val ivFoto      = view.findViewById<ImageView>(R.id.ivFotoMini)
        val btnGenerar  = view.findViewById<MaterialButton>(R.id.btnGenerarCarnet)
        val btnEntregado= view.findViewById<MaterialButton>(R.id.btnMarcarEntregado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_socio_carnet, parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = getItem(position)
        holder.tvNroSocio.text = "N° ${position + 1}"
        holder.tvNombre.text    = "${item.nombre} ${item.apellido}"
        holder.tvDni.text       = "DNI: ${item.dni}"
        holder.tvEstado.text    = item.estadoPago
        holder.chipEntrega.text = if (item.carnetEntregado) "Entregado" else "Pendiente entrega"
        holder.chipEntrega.isChecked = item.carnetEntregado

        if (item.fotoCarnet != null) {
            val bmp = BitmapFactory.decodeByteArray(item.fotoCarnet, 0, item.fotoCarnet.size)
            holder.ivFoto.setImageBitmap(bmp)
        } else {
            holder.ivFoto.setImageResource(R.drawable.ic_sport_club)
        }

        holder.btnGenerar.setOnClickListener   { onGenerarCarnet(item) }
        holder.btnEntregado.setOnClickListener { onMarcarEntregado(item) }
        holder.btnEntregado.isEnabled = !item.carnetEntregado
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<SocioConPersona>() {
            override fun areItemsTheSame(a: SocioConPersona, b: SocioConPersona) = a.nroSocio == b.nroSocio
            override fun areContentsTheSame(a: SocioConPersona, b: SocioConPersona) =
                a.carnetEntregado == b.carnetEntregado && a.estadoPago == b.estadoPago
        }
    }
}
