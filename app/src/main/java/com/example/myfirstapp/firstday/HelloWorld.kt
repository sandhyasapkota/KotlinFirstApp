package com.example.MyFirstApp.firstday

fun main() {
    var name: String ="sandhya"//mutable
    name="Ram"
    println(name)
    val age1 : Int=18 // immutable
    println("My name is "+ name)
    println("My name is ${name.uppercase()}")

    var a : Boolean = true
    var b : Char ='R'
    var c: Byte=12
    var d: Short = -354
    var e: Int= 123
    var f: Long = -23456L
    var g: Float = 5.44556F
    var h: Double=12.33444444
    println(a)
    println(b)
    println(c)
    println(d)
    println(e)
    println(f)
    println(g)
    println(h)

    var m: Double = 123.34
    var n: Int=m.toInt()
    var o:Byte=n.toByte()
    println(m)
    println(n)
    println(o)

    var x: String="Hello World"
    var y: Int = x.length
    var z: Boolean = a.equals("Hello World")
    var username: String="  Softwarica"
    println(username.trim())
    println(x);
    println(y)
    println(x.isEmpty())
    println(x.lowercase())
    println(x.uppercase())
    println(z)
    print(x.plus("Hello Girl!!!!"));

    var rollNumbers = arrayOf(11, 22, 33, 44)
    println(rollNumbers.contentToString())

    println("The first roll number is " + rollNumbers[0])
    println("The second roll number is " + rollNumbers[1])
    println("The third roll number is " + rollNumbers[2])
    println("The fourth roll number is " + rollNumbers[3])
    // String array
    var fruits = arrayOf("Apple", "Banana", "Mango")
    fruits[1] = "Orange"  // changing Banana → Orange
    println("The first fruit is " + fruits[0])
    println("The second fruit is " + fruits[1])
    println("The third fruit is " + fruits[2])

    println("Total fruits: " + fruits.size)

    //ArrayList
    var marks = arrayListOf(75, 80, 90)
    println(marks)

    println("The first mark is " + marks[0])
    println("The second mark is " + marks[1])
    println("The third mark is " + marks[2])

    marks.add(95)
    println("After adding one mark: $marks")
    var cities = arrayListOf("Kathmandu", "Pokhara", "Biratnagar")
    println(cities)
    cities[2] = "Lalitpur"
    println("Updated cities: $cities")
    cities.add("Dharan")
    println("Cities after adding one: $cities")
    println("Total cities: " + cities.size)

//Set
    val fruit = setOf("Apple", "Banana", "Mango", "Apple") // duplicates ignored
    println(fruit)
    println("Total fruits: " + fruit.size)

   //List
    val students = mutableListOf("Aayush", "Bikash", "Sujal")
    println(students)
    students.add("Nikita")
    students[1] = "Bishal"
    println("Updated list: " + students)
    println("The second student is " + students[1])
    println("Total students: " + students.size)

    //Map
    val countryCodes = mapOf("NP" to "Nepal", "IN" to "India", "US" to "United States")
    println(countryCodes)
    println("Country for key 'NP' is " + countryCodes["NP"])
    println("Total countries: " + countryCodes.size)

}