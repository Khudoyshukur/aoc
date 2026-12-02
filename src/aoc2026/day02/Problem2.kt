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
    val file = File("src/aoc2026/day02/input2.txt")
    val fileReader = FileReader(file)

    val input = fileReader.readText()
    val freq = IntArray(6)
    for (ins in input) {
        freq[indexMap[ins]!!]++
    }

    var curr = 'r'
    var distance = 0L
    val seen = mutableSetOf<Char>()

    while (seen.contains(curr).not()) {
        val currIndex = indexMap[curr]!!; seen.add(curr)
        var iter = if (currIndex == 0) 5 else currIndex - 1

        while (iter != currIndex) {
            if (freq[iter] == 0) {
                iter = if (iter == 0) 5 else iter - 1
            } else {
                curr = indexMap.keys.find { indexMap[it] == iter }!!

                if (seen.contains(curr).not()) {
                    distance += if (iter > currIndex) iter - currIndex  else (iter + 6) - currIndex
                }

                break
            }
        }
    }


    for (i in freq.indices) {
        if (freq[i] == 0) continue
        val mult = if (i == 0) freq[i] else freq[i] - 1

        distance += (6L * mult)
    }
    println(distance)
}