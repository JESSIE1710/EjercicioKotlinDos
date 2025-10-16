package com.example.ejercicioskotlindos

import android.R

fun main(){
    //ejercicio 1
    //print("Hola ")
    //print(" mundo ")

    //ejercicio 2
    //print("Escribe un entero")
    //val entero  = readln().toInt()
    //println (entero)


    //ejercicio 3
    /*
    print("Escribe un entero"); val intro = readln()
    try{
        val entero = intro.toInt(); println(entero)

    }catch (e: NumberFormatException){
        println("$intro no es un entero")
    }
    */
    //ejercicio 4 VARIABLES
    /*
    val numero :Int =2
    var certeza: Boolean = false
    println(numero)
    println(certeza)
    */

    val cuadrados = Array(7) { it * it}
    println("Contenido de 'cuadrados' : ${cuadrados.joinToString()}")

    val nombre = arrayOf("Helena", "toño","urtzi")
    println("Los nombres son ${nombre.joinToString ()}")
}