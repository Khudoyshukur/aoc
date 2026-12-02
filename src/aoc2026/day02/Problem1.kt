package aoc2026.day02

import java.io.File
import java.io.FileReader

private val indexMap = hashMapOf(
    'r' to 0,
    'o' to 1,
    'y' to 2,
    'g' to 3,
    'b' to 4,
    'v' to 5,
)

fun main() {
    val file = File("src/aoc2026/day02/input1.txt")
    val fileReader = FileReader(file)

    val input = fileReader.readText()
    var distance = 0
    var curr = 'r'
    for (next in input) {
        distance += steps(curr, next)
        curr = next
    }

    println(distance)
}

private fun steps(curr: Char, next: Char): Int {
    // roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
    if (curr == next) return 6

    val currIndex = indexMap[curr]!!
    val nextIndex = indexMap[next]!!

    if (nextIndex > currIndex) {
        return nextIndex - currIndex
    } else {
        return nextIndex + 6 - currIndex
    }
}