package com.example.myfirstapp.firstday

fun main() {
    // 1. Immutable List
     val colors = mutableListOf("red", "green", "blue")
    println("Colors before: $colors")

    // modify
    colors[0] = "pink"
    colors.add("yellow")
    colors.remove("green")

    println("Colors after: $colors")
    println("Index of blue: ${colors.indexOf("blue")}")

    // 2. Mutable List
    val nums = mutableListOf<String>("one", "two", "three")
    // Possible here
    nums[0] = "zero"
    nums.add("four")
    println("Mutable List")
    for (i in nums.indices) {
        println(i)
    }
}