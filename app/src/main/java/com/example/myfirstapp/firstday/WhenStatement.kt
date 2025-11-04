package com.example.myfirstapp.firstday

fun main() {
    val ch = 'G'
    when (ch) {
        in 'a'..'z' -> println("$ch is lowercase")
        in 'A'..'Z' -> println("$ch is uppercase")
        else -> println("$ch is not a letter")
    }
}