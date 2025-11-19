package com.example.listaempleados

/**
 * Esta es una "data class". Es una clase especial en Kotlin optimizada para guardar datos.
 * Define la estructura de un objeto Empleado.
 * Cada Empleado tendrá estas tres propiedades.
 */
data class Empleado(
    val nombre: String,
    val puesto: String,
    val telefono: String
)
