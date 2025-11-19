package com.example.listaempleados

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: EmpleadoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        title = "CheckIn Company - Empleados"

        recycler = findViewById(R.id.recyclerEmpleados)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.setHasFixedSize(true)

        val listaEmpleados = listOf(
            Empleado("Ana López", "Administrativa", "600123456"),
            Empleado("Carlos Pérez", "Técnico de soporte", "622987654"),
            Empleado("Lucía Torres", "Desarrolladora Android", "633222444"),
            Empleado("Miguel Romero", "Diseñador UX", "611555777"),
            Empleado("Sofía Gil", "Comercial", "699333888"),
            Empleado("Javier Marín", "CEO", "655111222"),
            Empleado("Ana López", "Administrativa", "600123456"),
            Empleado("Carlos Pérez", "Técnico de soporte", "622987654"),
            Empleado("Lucía Torres", "Desarrolladora Android", "633222444"),
            Empleado("Miguel Romero", "Diseñador UX", "611555777"),
            Empleado("Sofía Gil", "Comercial", "699333888"),
            Empleado("Javier Marín", "CEO", "655111222"),
            Empleado("Elena Ruiz", "Marketing Digital", "677888999")
        )

        // Configuramos el adapter con DOS callbacks
        adapter = EmpleadoAdapter(
            listaEmpleados,

            // CALLBACK 1: Clic corto
            onItemClick = { empleado, vista ->
                // Efecto visual para clic corto (verde claro)
                val colorOriginal = vista.background
                vista.setBackgroundColor(Color.parseColor("#E8F5E8"))

                vista.postDelayed({
                    vista.background = colorOriginal
                }, 300)

                Snackbar.make(vista, "📞 Llamar a: ${empleado.nombre}", Snackbar.LENGTH_SHORT).show()
            },

            // CALLBACK 2: Pulsación larga
            onItemLongClick = { empleado, vista ->
                // Efecto visual para pulsación larga (naranja)
                val colorOriginal = vista.background
                vista.setBackgroundColor(Color.parseColor("#FFE0B2"))

                vista.postDelayed({
                    vista.background = colorOriginal
                }, 500)

                // La Activity decide qué hacer con la pulsación larga
                Snackbar.make(vista,
                    "📧 Enviar email a: ${empleado.nombre}\n💼 Puesto: ${empleado.puesto}",
                    Snackbar.LENGTH_LONG
                ).show()

                // También podríamos mostrar un diálogo, abrir otra actividad, etc.
                // Toast.makeText(this, "Pulsación LARGA: ${empleado.nombre}", Toast.LENGTH_SHORT).show()
            }
        )

        recycler.adapter = adapter
    }
}