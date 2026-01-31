package com.example.lib

// Write a Kotlin function named calculateAverage that takes in a list
// of numbers and returns their average.

/*
fun main(){

    val num1 = 35
    val num2 = 55

    calculateAverage(num1,num2)

}

fun calculateAverage(num1: Int, num2: Int){
    println((num1 + num2) / 2)
}

 */

fun main(){
    val numbers = listOf(5, 10, 15, 20)

    val average = calculateAverage(numbers)

    println("Average is: $average")
}

fun calculateAverage(numbers: List<Int>): Double{
    var sum = 0
    var count = 0

    numbers.forEach { number ->
        sum += number
        count ++
    }
return sum.toDouble() / count
}
