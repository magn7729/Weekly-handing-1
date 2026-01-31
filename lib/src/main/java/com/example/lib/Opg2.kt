package com.example.lib

// Define two functions to print the maximum and the minimum number
// respectively among three numbers

fun main(){
    printMax(1,18,8)
    printMin(1,18,-8)
}

fun printMax(a: Int, b: Int, c: Int){
    val numbers = listOf(a,b,c)
    var max = numbers[0]

    numbers.forEach {number ->
        if (number > max)
            max = number
    }
    println("Max is: $max")
}

fun printMin(a: Int, b: Int, c: Int){
    val numbers = listOf(a,b,c)
    var min = numbers[0]

    numbers.forEach {number ->
        if(number < min)
            min = number
    }
    println("Min is: $min")
}