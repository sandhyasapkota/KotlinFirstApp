package com.example.myfirstapp.firstday

fun main() {
    val p = 2
    val q = 3
    val r = 4

    println("Addition of $p, $q and $r is ${add(p, q, r)}")
    println("Addition of $p and $q is ${add(p, q)}")
}

fun add(a: Int, b: Int): Int = a + b
fun add(a: Int, b: Int, c: Int): Int = a + b + c
