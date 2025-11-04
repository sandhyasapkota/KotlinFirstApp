package com.example.myfirstapp.firstday

fun main() {
    var city = "Paris"
    println("City: $city")
    city = "London"
    println("Changed to: $city")
    println("Length: ${city.length}")
    println("Concat: ${city + " - UK"}")

    val country = "France"
    println("Country: $country")
}