package com.example.lib

//Write a program that takes a numerical grade (0-100) as input and prints
// out the corresponding american letter grade. Implement a function
// calculateGrade that takes an integer parameter representing the grade
// and returns a string representing the letter grade according to the
// following scale:

fun main(){
    println("Enter your grade")
    val input = readln().toInt()

    val grade = calculateGrade(input)
    println("Your grade is:$grade")

}

fun calculateGrade(grade: Int): String {
    if (grade >= 90) {
        return ("A")
    } else if (grade >= 80) {
        return ("B")
    } else if (grade >= 70) {
        return ("C")
    } else if (grade >= 60) {
        return ("D")
    } else {
        return ("F")
    }
}