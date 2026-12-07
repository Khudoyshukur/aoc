package aoc2026.day05

import java.io.File
import java.io.FileReader

fun main() {
    val file = File("src/aoc2026/day05/input1.txt")
    val fileReader = FileReader(file)

    val input = fileReader.readText()
    val commands = input.split(" ")

    var resSet = mutableSetOf<Long>(0L)
    fun press(path: MutableList<String>) {
        if (path.size == 3) {
            var curr = 0L
            path.forEach { curr = execCommand(curr, it) }
            resSet.add(curr)

            return
        }

        for (command in commands) {
            path.add(command)
            press(path)
            path.removeLast()
        }
    }
    press(mutableListOf())

    println(resSet.sum())
}

private fun execCommand(curr: Long, command: String): Long {
    return when {
        command.contains("bksp") -> {
            curr / 10
        }
        command.contains("oct") -> { curr.toOctalLong() }
        command.contains("->") -> {
            val A = command.substringBefore("->").filter { it.isDigit() }
            val B = command.substringAfter("->").filter { it.isDigit() }

            curr.toString().replace(A, B).toLong()
        }
        command.contains("/") -> {
            curr / (command.filter { it.isDigit() }.toLong())
        }
        command.contains("*") -> {
            curr * command.filter { it.isDigit() }.toLong()
        }
        else -> {
            (curr * 10) + command.filter { it.isDigit() }.toLong()
        }
    }
}

private fun Long.toOctalLong(): Long {
    var n = this
    var result = 0L
    var multiplier = 1L

    while (n != 0L) {
        result += (n and 7L) * multiplier
        n = n ushr 3
        multiplier *= 10L
    }
    return result
}