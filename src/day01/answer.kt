package day01

import java.io.File
import java.util.PriorityQueue

fun part1(itemIds: List<Int>): Int {
    val itemIdCounts = HashMap<Int, Int>()

    itemIds.forEach {
        val itemCount = itemIdCounts.getOrDefault(it, 0)
        itemIdCounts[it] = itemCount + 1
    }

    val minHeap = PriorityQueue<Pair<Int, Int>>(compareBy { it.first })

    for ((key, value) in itemIdCounts) {
        if (minHeap.isEmpty()) {
            minHeap.add(Pair(value, key))
            continue
        }
        if (value > minHeap.peek().first) {
            minHeap.add(Pair(value, key))
        }
        if (minHeap.size > 3) {
            minHeap.remove()
        }
    }

    val topItemIds = minHeap.map { it.second }

    return topItemIds.reduce { acc, i -> acc * i }
}

fun part2(itemIds: List<Int>): Int {
    val itemIdCounts = HashMap<Int, Int>()

    itemIds.forEach {
        val itemCount = itemIdCounts.getOrDefault(it, 0)
        itemIdCounts[it] = itemCount + 1
    }

    val maxHeap = PriorityQueue<Pair<Int, Int>>(compareByDescending { it.first })

    for ((key, value) in itemIdCounts) {
        if (maxHeap.isEmpty()) {
            maxHeap.add(Pair(value, key))
            continue
        }
        if (value < maxHeap.peek().first) {
            maxHeap.add(Pair(value, key))
        }
        if (maxHeap.size > 3) {
            maxHeap.remove()
        }
    }

    val topItemIds = maxHeap.map { it.second }

    return topItemIds.reduce { acc, i -> acc * i }
}

fun parseInput(path: String): List<Int> {
    val lines = File(path).readLines()
    return lines.map { it.toInt() }
}

fun main() {
    val sampleInput = parseInput("src/day01/sample_input.txt")
    val actualInput = parseInput("src/day01/input.txt")
    println("Part 1")
    println("Sample Input: " + part1(sampleInput))
    println("Actual Input: " + part1(actualInput))

    println("")

    println("Part 2")
    println("Actual Input: " + part2(actualInput))
}