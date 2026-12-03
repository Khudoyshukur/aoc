package aoc2026.day03

import java.io.File
import java.io.FileReader


fun main() {
    val file = File("src/aoc2026/day03/input2.txt")
    val fileReader = FileReader(file)

    val input = fileReader.readText()
    val rows = input.split("\n")

    val m = rows.size
    val n = rows[0].length

    var ans = 0L

    for (i in 0 until m) {
        for (j in 0 until n) {
            for (k in i until m) {
                for (l in j until n) {
                    if (i == k && j == l) continue
                    if (l == j) continue
                    if (rows[i][j] != '#') continue
                    if (rows[k][l] != '#') continue

                    val squareSide = l - j
                    val drop = k - i

                    if (rows.getOrNull(k + squareSide)?.getOrNull(l - drop) != '#') continue
                    if (rows.getOrNull(i + squareSide)?.getOrNull(j - drop) != '#') continue

                    ans++
                }
            }
        }
    }

    println(ans)
}