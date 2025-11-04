package com.example.myfirstapp.firstday

fun main() {
    val animals = listOf("cat", "dog", "rabbit")
    for ((index, animal) in animals.withIndex()) {
        println("Animal at index $index is $animal")
    }
}