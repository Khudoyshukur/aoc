package aoc2026.day07

import java.io.File
import java.io.FileReader

private val instructionMap = hashMapOf<String, String>()

fun main() {
    val file = File("src/aoc2026/day07/input1.txt")
    val fileReader = FileReader(file)

    val input = fileReader.readText()
    for (line in input.split("\n")) {
        val point = line.substringBefore("is").trim()
        val destination = line.substringAfter("is").trim()

        instructionMap[point] = destination
    }

    fun eval(destination: String): Pair<Long, Long> {
        if (destination.contains("at")) {
            val coords = destination.filter { it.isDigit() || it == ',' || it == '-' }
            return Pair(
                coords.substringBefore(",").toLong(),
                coords.substringAfter(",").toLong(),
            )
        }

        if (destination.contains("between")) {
            val twoPoints = destination.trim().removePrefix("between").trim()
            val pointOne = twoPoints.substringBefore("and").trim()
            val pointTwo = twoPoints.substringAfter("and").trim()

            val pointOneCoords = eval(instructionMap[pointOne]!!)
            val pointTwoCoords = eval(instructionMap[pointTwo]!!)

            return Pair(
                (pointOneCoords.first + pointTwoCoords.first) / 2,
                (pointOneCoords.second + pointTwoCoords.second) / 2
            )
        }

        if (destination.contains("from")) {
            val nextCoords = eval(
                instructionMap[destination.substringAfter("from").trim()]!!
            )

            val additionCoords = destination.substringBefore("from").trim().split(",")
            val additionX = if (additionCoords[0].contains("-")) {
                -additionCoords[0].filter { it.isDigit() }.toLong()
            } else {
                additionCoords[0].filter { it.isDigit() }.toLong()
            }
            val additionY = if (additionCoords[1].contains("-")) {
                -additionCoords[1].filter { it.isDigit() }.toLong()
            } else {
                additionCoords[1].filter { it.isDigit() }.toLong()
            }

            return Pair(
                nextCoords.first + additionX,
                nextCoords.second + additionY
            )
        }

        throw IllegalStateException("Unknow state $destination")
    }

    while (instructionMap["X"] == null) {
        for ((point, instruction) in instructionMap) {
            println("$point => $instruction")

            val eval = runCatching { eval(instruction) }.getOrNull()
            if (eval != null) {
                instructionMap[point] = "at ${eval.first},${eval.second}"
            }
        }
    }

    println(eval(instructionMap["X"]!!))
}