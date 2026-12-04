package aoc2026.day04

import java.io.File
import java.io.FileReader

fun main() {
    val file = File("src/aoc2026/day04/input1.txt")
    val fileReader = FileReader(file)

    val input = fileReader.readText()
    var ans = 0L

    for (input in input.split("\n")) {
        ans += minInstructions(input)
    }

    println(ans)
}

private fun minInstructions(input: String): Long {
    var min = Long.MAX_VALUE
    for (curr in input.indices) {
        val strArr = input.toCharArray()
        var iter = 0
        var nextCurr = curr + 1

        while (nextCurr < strArr.size) {
            if (strArr[nextCurr] == strArr[iter]) {
                nextCurr++
                iter = if (iter == curr) 0 else iter+1

                continue
            }

            if (strArr[iter] == '?') {
                strArr[iter] = strArr[nextCurr]

                nextCurr++
                iter = if (iter == curr) 0 else iter+1

                continue
            }

            if (strArr[nextCurr] == '?') {
                strArr[nextCurr] = strArr[iter]

                nextCurr++
                iter = if (iter == curr) 0 else iter+1

                continue
            }

            break
        }

        if (nextCurr == strArr.size) {
            min = minOf(min, curr + 1L)
        }
    }

    return min
}