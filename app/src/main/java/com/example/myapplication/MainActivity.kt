package com.example.myapplication

fun main() {
    val dictionary = mapOf(
        "Achyut" to "Master.",
        "Unish" to "Member.",
        "Samsung" to "Andriod.",
        "Book" to "A collection of written pages.",
        "Car" to "A vehicle used for traveling."
    )

    print("Enter a word: ")
    val word = readLine()

    if (dictionary.containsKey(word)) {
        println("Meaning: ${dictionary[word]}")
    } else {
        println("Word not found in dictionary.")
    }
}