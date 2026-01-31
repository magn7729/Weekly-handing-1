package com.example.lib

//Write a Kotlin function named filterWordsByLength that takes in a list
// of strings and a minimum length, and returns a list containing only the
// words that have a length greater than or equal to the specified minimum
// length.
//Use filter function and lambda expressions

fun main() {
    val words = listOf("Harboe", "Is", "Nød", "Iphone", "Nøgle")

    val result = filterWordsByLength(words, 4)

    println(result)
}

fun filterWordsByLength(words: List<String>, minLength: Int): List<String> {
    return words.filter { word ->
        word.length >= minLength
    }
}