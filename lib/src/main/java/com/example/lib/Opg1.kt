package com.example.lib

import kotlin.compareTo

// A person is elligible to vote if his/her age is greater than or equal to
// 18. Define a method to find out if he/she is elligible to vote. Let the
// user input their age. Get inspiration in the terminal output below:

fun main(){

    println("Please enter your age: ")

    val stringInput = readln()
    val age = stringInput.toInt()
    println(stringInput.toInt())
    checkAge(age)
}

fun checkAge(age: Int){
    if(age >= 18){
        println("You are eligible to vote")
    } else{
        println("You are not eligible to vote")
    }
}

