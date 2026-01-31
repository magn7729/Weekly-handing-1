package com.example.lib

// Write a program that takes your full name as input and displays the
// abbreviations of the first and middle names except the last name
// which is displayed as it is.

//For example, if your name is Robert Brett Roser, then the output
// should be R.B. Roser. Or Benjamin Dalsgaard Hughes will be B.D. Hughes

fun main() {

    println("Enter your full name")
    val fullName = readln()
    val parts = fullName.split(" ")



    // Får et navn af gangen
    for (name in parts) {
        if (name == parts.last()) {
            print(" ")
            print(name)
        } else {
            print(name[0])
            print(".")
        }
    }
}



