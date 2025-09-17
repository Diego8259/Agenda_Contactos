package com.example.myapplication

class Agenda {
    private val contactos=mutableListOf<Contacto>()
    fun agregarContactos(nombre:String, telefono:String){
        val nuevoContacto=Contacto(nombre,telefono)
        contactos.add(nuevoContacto)
    }
    fun mostrarContactos(){
        if(contactos.isEmpty()){
            println("No hay contactos en la agenda:");
        }else{
            println("Lista de contactos")
            contactos.forEachIndexed { index, contacto -> println("${index+1}.${contacto}")
        }
        }
    }
    fun buscarContacto(nombre:String):Contacto?{
        val resultado=contactos.find {it.nombre==nombre}
        if (resultado!=null){
            println("Contacto encontrado:$resultado")
        }else{
            println("No se encontro ningun contacto con el nombre \"$nombre\".")
        }
        return resultado;
    }
}