package aoc2025.day12

import java.io.File
import java.io.FileReader

fun main() {

    val file = File("src/aoc2025/day12/input.txt")
    val fileReader = FileReader(file)

    val input = fileReader.readText()
    val lines = input.split("\n")
}