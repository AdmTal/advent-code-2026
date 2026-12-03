package day03

import java.io.File

typealias Graph = Map<Int, Set<Int>>
typealias Dimensions = Pair<Int, Int>

fun coord_exists(graph: Graph, x: Int, y: Int): Boolean {
    return x in graph && y in graph[x].orEmpty()
}

fun part1(dimensions: Dimensions, tree_coords: Graph): Int {
    var num_trees = 0

    val height = dimensions.first
    val width = dimensions.second

    // For every Tree - check if three remaining corner trees exist, going RIGHT,DOWN,RD DIAG, until hit BOUNDS
    tree_coords.forEach { row_ind, cols ->
        cols.forEach {
            var steps = 0
            val col_ind = it
            for (i in row_ind + 1..<height) {
                steps += 1
                // Check for existence of the 3 other corners
                if (
                // UpperRight Corner
                    coord_exists(tree_coords, row_ind, col_ind + steps)
                    // Lower Right Corner
                    && coord_exists(tree_coords, row_ind + steps, col_ind + steps)
                    // Lower Left Corner
                    && coord_exists(tree_coords, row_ind + steps, col_ind)
                ) {
                    num_trees += 1
                }
            }
        }
    }

    return num_trees
}

fun parseInput(path: String): Pair<Dimensions, Graph> {
    val lines = File(path).readLines()

    val tree_coords = mutableMapOf<Int, MutableSet<Int>>()

    val dims = Dimensions(lines.count(), lines[0].length)

    lines.forEachIndexed { row_idx, row ->
        row.forEachIndexed { col_idx, col ->
            if (col != '#') {
                return@forEachIndexed
            }
            tree_coords.getOrPut(row_idx) { mutableSetOf() }.add(col_idx)
        }
    }

    return Pair(dims, tree_coords)
}

fun main() {
    val test_cases = mapOf<String, Int>(
        "src/day03/example_1.txt" to 1,
        "src/day03/example_2.txt" to 1,
        "src/day03/example_3.txt" to 1,
        "src/day03/example_4.txt" to 1,
        "src/day03/example_5.txt" to 2,
        "src/day03/example_6.txt" to 2,
        "src/day03/example_7.txt" to 2,
        "src/day03/example_8.txt" to 2,
        "src/day03/example_9.txt" to 5,
        "src/day03/example_10.txt" to 30,
    )
    test_cases.forEach { filepath, expected ->
        val input = parseInput(filepath)
        val actual = part1(input.first, input.second)
        if (actual != expected) {
            println("$filepath expected $expected but got $actual")
        }
    }

    val input = parseInput("src/day03/input.txt")
    val answer = part1(input.first, input.second)
    println("Part 1: $answer")
}