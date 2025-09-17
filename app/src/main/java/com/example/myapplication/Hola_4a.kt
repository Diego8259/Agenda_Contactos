package com.example.myapplication

import java.util.Scanner

fun main(){
    val agenda=Agenda();
    val scanner= Scanner(System. `in`)
    var opcion: Int
    do{
        println("\n....Mi agenda......")
        println("1. Añadir nuevo contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir");
        println("Elige una opcion...")

        opcion = scanner.nextLine().toIntOrNull() ?: -1
        when(opcion){
            1->{
                print("Ingresa el nombre: ")
                val nombre = scanner.nextLine()
                print("Ingresa el teléfono: ")
                val telefono = scanner.nextLine()
                agenda.agregarContactos(nombre,telefono)

            }
            2 -> {
                agenda.mostrarContactos()
            }
            3 -> {
                print("Ingresa el nombre a buscar: ")
                val nombreBuscado = scanner.nextLine()
                val contactoEncontrado = agenda.buscarContacto(nombreBuscado)
                if (contactoEncontrado != null) {
                    println(" Resultado: ${contactoEncontrado.nombre} - ${contactoEncontrado.telefono}")
                } else {
                    println("No se encontró el contacto.")
                }
            }
            4 -> {
                println("Saliendo de la agenda. ¡Hasta pronto!")
            }
            else -> {
                println("Opción inválida. Intenta de nuevo.")
            }
        }
    }while(opcion!=4)
}