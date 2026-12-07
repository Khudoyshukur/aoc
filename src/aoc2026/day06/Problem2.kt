package aoc2026.day06

import java.io.File
import kotlin.math.sqrt

private data class Coord(val x: Int, val y: Int)

fun main() {
    val input = File("src/aoc2026/day06/input2.txt").readText()

    val graph = hashMapOf<Int, MutableSet<Int>>()
    for (rawLine in input.lines()) {
        val line = rawLine.trim()
        if (line.isEmpty()) continue

        val from = line.substringBefore("-").toInt()
        val toList = line.substringAfter("-").split(",").map { it.trim().toInt() }

        for (to in toList) {
            graph.computeIfAbsent(from) { mutableSetOf() }.add(to)
            graph.computeIfAbsent(to) { mutableSetOf() }.add(from)
        }
    }

    val totalNodes = graph.size
    val n = sqrt(totalNodes.toDouble()).toInt()
    require(n * n == totalNodes) { "Expected square grid, got $totalNodes nodes" }

    val matrix = Array(n) { IntArray(n) { -1 } }
    val placed = hashSetOf<Int>()

    // 1. Pick any corner (degree 2) as (0, 0)
    val startCorner = graph.entries.first { it.value.size == 2 }.key
    val cornerNeighbors = graph[startCorner]!!.toList()

    matrix[0][0] = startCorner
    matrix[0][1] = cornerNeighbors[0]
    matrix[1][0] = cornerNeighbors[1]
    placed.add(startCorner)
    placed.add(cornerNeighbors[0])
    placed.add(cornerNeighbors[1])

    // 2. Fill top row (0, c) using border nodes (degree <= 3)
    for (c in 2 until n) {
        val prev = matrix[0][c - 1]
        val next = graph[prev]!!.first { it !in placed && graph[it]!!.size <= 3 }
        matrix[0][c] = next
        placed.add(next)
    }

    // 3. Fill left column (r, 0) using border nodes (degree <= 3)
    for (r in 2 until n) {
        val prev = matrix[r - 1][0]
        val next = graph[prev]!!.first { it !in placed && graph[it]!!.size <= 3 }
        matrix[r][0] = next
        placed.add(next)
    }

    // 4. Fill every remaining cell (r, c) as the unique common neighbor of (r-1, c) and (r, c-1)
    for (r in 1 until n) {
        for (c in 1 until n) {
            val top = matrix[r - 1][c]
            val left = matrix[r][c - 1]
            val next = graph[top]!!.first { it !in placed && it in graph[left]!! }
            matrix[r][c] = next
            placed.add(next)
        }
    }

    // Sanity check Part 1 center
    println("Center (${n / 2}, ${n / 2}): ${matrix[n / 2][n / 2]}")

    val targets = mapOf(
        1 to Coord(47, 30),
        2 to Coord(29, 59),
        3 to Coord(56, 35)
    )

    var answer: Coord? = null

    fun processMatrix(current: Array<IntArray>) {
        if (answer != null) return

        val positions = hashMapOf<Int, Coord>()
        for (r in current.indices) {
            for (c in current[r].indices) {
                positions[current[r][c]] = Coord(r, c)
            }
        }

        val offsets = targets.mapNotNull { (id, target) ->
            positions[id]?.let { pos -> Coord(target.x - pos.x, target.y - pos.y) }
        }.toSet()

        if (offsets.size == 1 && targets.keys.all { it in positions }) {
            val offset = offsets.first()
            positions[2026]?.let { p2026 ->
                answer = Coord(p2026.x + offset.x, p2026.y + offset.y)
            }
        }
    }

    for (candidate in allOrientations(matrix)) {
        processMatrix(candidate)
        if (answer != null) break
    }

    println("ID 2026 coordinates: ${answer?.x},${answer?.y}")
}

private fun allOrientations(base: Array<IntArray>): List<Array<IntArray>> {
    val r0 = copyMatrix(base)
    val r90 = rotateRightCopy(r0)
    val r180 = rotateRightCopy(r90)
    val r270 = rotateRightCopy(r180)

    return listOf(
        r0,
        r90,
        r180,
        r270,
        flipHorizontalCopy(r0),
        flipVerticalCopy(r0),
        flipMainDiagonalCopy(r0),
        flipAntiDiagonalCopy(r0)
    )
}

private fun copyMatrix(m: Array<IntArray>): Array<IntArray> =
    Array(m.size) { r -> m[r].clone() }

private fun rotateRightCopy(m: Array<IntArray>): Array<IntArray> {
    val n = m.size
    val out = Array(n) { IntArray(n) }
    for (r in 0 until n) {
        for (c in 0 until n) {
            out[c][n - 1 - r] = m[r][c]
        }
    }
    return out
}

private fun flipHorizontalCopy(m: Array<IntArray>): Array<IntArray> {
    val n = m.size
    val out = copyMatrix(m)
    for (r in 0 until n) {
        for (c in 0 until n / 2) {
            val tmp = out[r][c]
            out[r][c] = out[r][n - 1 - c]
            out[r][n - 1 - c] = tmp
        }
    }
    return out
}

private fun flipVerticalCopy(m: Array<IntArray>): Array<IntArray> {
    val n = m.size
    val out = copyMatrix(m)
    for (r in 0 until n / 2) {
        val tmp = out[r]
        out[r] = out[n - 1 - r]
        out[n - 1 - r] = tmp
    }
    return out
}

private fun flipMainDiagonalCopy(m: Array<IntArray>): Array<IntArray> {
    val n = m.size
    val out = Array(n) { IntArray(n) }
    for (r in 0 until n) {
        for (c in 0 until n) {
            out[c][r] = m[r][c]
        }
    }
    return out
}

private fun flipAntiDiagonalCopy(m: Array<IntArray>): Array<IntArray> {
    val n = m.size
    val out = Array(n) { IntArray(n) }
    for (r in 0 until n) {
        for (c in 0 until n) {
            out[n - 1 - c][n - 1 - r] = m[r][c]
        }
    }
    return out
}