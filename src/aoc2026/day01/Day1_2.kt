package aoc2026.day01

import java.io.File
import java.io.FileReader
import kotlin.math.abs

fun main() {
    val file = File("src/aoc2026/day01/input1.txt")
    val fileReader = FileReader(file)

    val input = fileReader.readText()
    val inputs = input.split("\n").map { it.trim().toLong() }

    val map = hashMapOf<Long, Int>()
    for (input in inputs) { map[input] = (map[input] ?: 0) + 1 }

    val ids = map.keys.sortedBy { map[it]!! }.take(3)
    var res = 1L
    for (id in ids) { res *= id }

    println(res)
}