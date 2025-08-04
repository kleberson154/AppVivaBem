package com.kleberson.vivabem.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.kleberson.vivabem.R
import com.kleberson.vivabem.model.Medicines
import java.text.SimpleDateFormat
import java.util.Locale

class MedicineAdapter(private val medicines: MutableList<Medicines>): RecyclerView.Adapter<MedicineAdapter.ViewHolder>() {
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nome: TextView = itemView.findViewById(R.id.textViewNameMedicine)
        val time: TextView = itemView.findViewById(R.id.textViewTimeMedicine)

        fun bind(medicines: Medicines) {
            nome.text = medicines.name
            time.text = SimpleDateFormat("HH:mm", Locale.getDefault()).format(medicines.time)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_medicine, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val medicine = medicines[position]
        holder.nome.text = medicine.name
        holder.time.text = medicine.time

        holder.itemView.setOnLongClickListener{
            medicines.removeAt(position)
            notifyItemRemoved(position)
            true
        }
    }

    override fun getItemCount() = medicines.size
}