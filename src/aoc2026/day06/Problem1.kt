package aoc2026.day06

import java.io.File
import java.io.FileReader

fun main() {
    val file = File("src/aoc2026/day06/input1.txt")
    val fileReader = FileReader(file)

    val input = fileReader.readText()

    val graph = hashMapOf<Int, MutableSet<Int>>()
    for (line in input.split("\n")) {
        val from = line.substringBefore("-").toInt()
        val toList = line.substringAfter("-").split(",").map { it.toInt() }

        for (to in toList) {
            graph[from] = (graph[from] ?: mutableSetOf()).also { it.add(to) }
            graph[to] = (graph[to] ?: mutableSetOf()).also { it.add(from) }
        }
    }

    fun removeNode(node: Int) {
        graph[node]?.forEach { graph[it]?.remove(node) }
        graph.remove(node)
    }

    while (graph.keys.size > 1) {
        //println(graph)

        val nodes = mutableListOf<Int>()
        for ((node, connections) in graph) {
            if (connections.size < 4) {
                nodes.add(node)
            }
        }

        nodes.forEach { removeNode(it) }
    }

    println(graph.keys.first())
}