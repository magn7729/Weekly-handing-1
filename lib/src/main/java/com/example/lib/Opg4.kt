package com.example.lib

// Write a method that returns if a user has input a valid CPR number.
//A valid CPR number has:
//10 Digits.
//The first 2 digits are not above 31.
//The middle 2 digits are not above 12.
//The method returns true if the CPR number is valid, false if it is not.

fun main(){
    println(isValidCpr("0102031234"))
    println(isValidCpr("3212999999"))
    println(isValidCpr("1200130000"))
}

fun isValidCpr(input: String): Boolean{
    // Tjek om længde er præcis 10
    if (input.length != 10) return false
    // Tjek alle tegn er tal med .all og isDigit
    if (!input.all {it.isDigit()}) return false

    // Hent dag -> De to første cifre i CPR
    val digit1 = input[0]
    val digit2 = input[1]
    val day = (""+digit1+digit2).toInt()

    // Tjek måned -> Anden omgang cifre i CPR.
    val monthDigit1 = input[2]
    val monthDigit2 = input[3]
    val monthDigit = (""+monthDigit1+monthDigit2).toInt()

    // Tjekker om reglerne er gældene
    if(day > 31) return false
    if(monthDigit > 12) return false

    // Hvis tallene er valide returnerer vi true
    return true
}