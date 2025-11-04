package com.example.myfirstapp.firstday

fun main() {
    // 1. Immutable set
    val evenNumbers = setOf<Int>(2, 4, 6, 8, 8) // Same elements are discarded as one
//    evenNumbers.add(10)
    println(evenNumbers)

    // 2. Mutable set
   val ids = mutableSetOf(101, 102, 103)
    println("Initial IDs: $ids")
    ids.add(104)
    ids.remove(102)
    println("Updated IDs: $ids")
    println("Size: ${ids.size}")
}