package com.sportclub.app.ui.admin.crud

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.sportclub.app.R
import com.sportclub.app.data.db.entities.Usuario
import java.text.SimpleDateFormat
import java.util.*

class AdminAdapter(
    private val onEdit: (Usuario) -> Unit,
    private val onDelete: (Usuario) -> Unit
) : ListAdapter<Usuario, AdminAdapter.ViewHolder>(DIFF) {

    private var fullList: List<Usuario> = emptyList()
    private val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

    override fun submitList(list: List<Usuario>?) {
        fullList = list ?: emptyList()
        super.submitList(list)
    }

    fun filter(query: String) {
        val filtered = if (query.isBlank()) fullList
        else fullList.filter { it.username.contains(query, ignoreCase = true) || it.id.toString().contains(query) }
        super.submitList(filtered)
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvId       = view.findViewById<TextView>(R.id.tvAdminId)
        val tvUsername = view.findViewById<TextView>(R.id.tvAdminUsername)
        val tvFecha    = view.findViewById<TextView>(R.id.tvAdminFecha)
        val tvEstado   = view.findViewById<TextView>(R.id.tvAdminEstado)
        val btnEdit    = view.findViewById<ImageButton>(R.id.btnEditAdmin)
        val btnDel     = view.findViewById<ImageButton>(R.id.btnDeleteAdmin)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_admin, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.tvId.text = "#${item.id}"
        holder.tvUsername.text = item.username
        holder.tvFecha.text = sdf.format(Date(item.fechaCreacion))
        holder.tvEstado.text = if (item.activo) "Activo" else "Inactivo"
        holder.btnEdit.setOnClickListener { onEdit(item) }
        holder.btnDel.setOnClickListener { onDelete(item) }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Usuario>() {
            override fun areItemsTheSame(a: Usuario, b: Usuario) = a.id == b.id
            override fun areContentsTheSame(a: Usuario, b: Usuario) = a == b
        }
    }
}
