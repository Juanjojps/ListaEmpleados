package com.example.listaempleados

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * El Adapter ahora recibe DOS funciones callback:
 * - onItemClick: para clic corto
 * - onItemLongClick: para pulsación larga
 */
class EmpleadoAdapter(
    private val lista: List<Empleado>,
    private val onItemClick: (Empleado, View) -> Unit,
    private val onItemLongClick: (Empleado, View) -> Unit // Nuevo callback para pulsación larga
) : RecyclerView.Adapter<EmpleadoAdapter.EmpleadoViewHolder>() {

    class EmpleadoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        private val tvPuesto: TextView = itemView.findViewById(R.id.tvPuesto)
        private val tvTelefono: TextView = itemView.findViewById(R.id.tvTelefono)

        fun bind(emp: Empleado, onItemClick: (Empleado, View) -> Unit, onItemLongClick: (Empleado, View) -> Unit) {
            tvNombre.text = emp.nombre
            tvPuesto.text = emp.puesto
            tvTelefono.text = emp.telefono

            // Clic corto - igual que antes
            itemView.setOnClickListener {
                onItemClick(emp, itemView)
            }

            // Pulsación larga - nuevo evento
            itemView.setOnLongClickListener {
                onItemLongClick(emp, itemView)
                true  // ¡IMPORTANTE! Indica que el evento está "consumido"
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmpleadoViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_empleado, parent, false)
        return EmpleadoViewHolder(vista)
    }

    override fun onBindViewHolder(holder: EmpleadoViewHolder, position: Int) {
        holder.bind(lista[position], onItemClick, onItemLongClick)
    }

    override fun getItemCount(): Int = lista.size
}