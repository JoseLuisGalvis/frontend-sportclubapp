package com.sportclub.app.ui.admin.reportes

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.sportclub.app.R

class ReportesAdapter : ListAdapter<ReporteRow, ReportesAdapter.VH>(DIFF) {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvCol1 = view.findViewById<TextView>(R.id.tvCol1)
        val tvCol2 = view.findViewById<TextView>(R.id.tvCol2)
        val tvCol3 = view.findViewById<TextView>(R.id.tvCol3)
        val tvCol4 = view.findViewById<TextView>(R.id.tvCol4)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_reporte_row, parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = getItem(position)
        holder.tvCol1.text = item.col1
        holder.tvCol2.text = item.col2
        holder.tvCol3.text = item.col3
        holder.tvCol4.text = item.col4
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<ReporteRow>() {
            override fun areItemsTheSame(a: ReporteRow, b: ReporteRow) = a.col1 == b.col1
            override fun areContentsTheSame(a: ReporteRow, b: ReporteRow) = a == b
        }
    }
}
