package com.example.myfirstapp.firstday

fun main() {
    // 1. Immutable Map
    val countriesCapital = mapOf<String, String>(
        "Nepal" to "Kathmandu",
        "India" to "New Delhi"
    )
    // Not possible
//    countriesCapital.put("Russia", "Moscow")
    println("Keys : ${countriesCapital.size}")
    println("Values : ${countriesCapital.values}")
    println(countriesCapital["Nepal"])

    // 2. Mutable Map
     val prices = mutableMapOf(
        "pen" to 10,
        "notebook" to 50
    )

    // add / update
    prices["eraser"] = 5
    prices["pen"] = 12 // updated price

    println("Items count: ${prices.size}")
    println("All items: ${prices.keys}")
    println("Price of pen: ${prices["pen"]}")
}