package com.example.variables92

/**
 * Project: Variables92
 * From: com.example.variables92
 * Created by: jorge
 * On: 23/06/2026
 * All rights reserved: 2026
 */

var listaParticipantes = mutableListOf<String>()
var puntosParticipante = mutableListOf<MutableList<Int>>()

val categoria = arrayOf(
    "Leyenda",
    "Experto",
    "Competidor",
    "Novato"
)

fun main() {
    while (true) {
        mostrarMenus()
        val opcion = readln().toInt()
        when (opcion) {

            1 -> registrarParticipante()
            2 -> registrarPuntos()
            3 -> consultarParticipante()
            5 -> {
                println("¿Está seguro de salir? (S/N)")
                val respuesta = readln().uppercase().firstOrNull()

                if (respuesta == 'S') {
                    println("Saliendo del sistema... ¡Hasta luego!")
                    return
                }
            }
            else -> println("Opción no válida. Intente de nuevo.")
        }
    }
}
fun mostrarMenus() {
    println(
        """
        ==========================================
        Sistema de Registro de Participantes
        ==========================================
        
        1. Registrar participante
        2. Registrar puntos
        3. Consultar participante
        4. Salir
        
        Seleccione una opción:
    """.trimIndent()
    )
}
fun registrarParticipante() {
    while (true) {
        println("Ingrese el nombre del participante:")
        val nombreParticipante = readln().lowercase().trim()
        if (nombreParticipante.isBlank()) {
            println("Nombre inválido")
        } else if (listaParticipantes.contains(nombreParticipante)) {
            println("El participante ya existe")
        } else {
            listaParticipantes.add(nombreParticipante)
            puntosParticipante.add(mutableListOf())
            println("Participante registrado correctamente")
        }
        val seguirIngresandoParticipantes = preguntarSeguirIngresando()
        if (!seguirIngresandoParticipantes) break
    }
}
fun registrarPuntos() {
    if (listaParticipantes.isEmpty()) {
        println("No hay participantes registrados")
        return
    }
    imprimirParticipantes()
    println("Ingrese el nombre del participante:")
    val nombre = readln().lowercase().trim()
    if (!listaParticipantes.contains(nombre)) {
        println("Participante no encontrado")
    } else {
        println("Ingrese los puntos obtenidos:")
        val puntos = readln().toInt()
        if (puntos <= 0) {
            println("Los puntos deben ser mayores a 0")
        } else {
            val posicion = listaParticipantes.indexOf(nombre)
            puntosParticipante[posicion].add(puntos)
            println("Puntos registrados correctamente")
        }
    }
}
fun consultarParticipante() {
    if (listaParticipantes.isEmpty()) {
        println("No hay participantes registrados")
        return
    }
    imprimirParticipantes()
    println("Ingrese el nombre del participante:")
    val nombre = readln().lowercase().trim()
    if (!listaParticipantes.contains(nombre)) {
        println("Participante no encontrado")
    } else {
        val posicion = listaParticipantes.indexOf(nombre)
        val totalPuntos = puntosParticipante[posicion].sum()
        println(
            """
            
            ===== INFORMACIÓN DEL PARTICIPANTE =====
            
            Nombre: ${listaParticipantes[posicion]}
            Total de puntos: $totalPuntos
            Categoría: ${obtenerCategoria(totalPuntos)}
            
        """.trimIndent()
        )
    }
}
fun imprimirParticipantes() {

    println("\nParticipantes registrados:")

    for (i in listaParticipantes.indices) {
        println(listaParticipantes[i])
    }
}

fun obtenerCategoria(totalPuntos: Int): String {

    return when {

        totalPuntos >= 1000 -> categorias[0]
        totalPuntos >= 500 -> categorias[1]
        totalPuntos >= 200 -> categorias[2]
        else -> categorias[3]
    }
}