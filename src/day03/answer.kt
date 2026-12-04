package day03

import java.io.File
import kotlin.collections.getOrPut

typealias Graph = Map<Int, Set<Int>>
typealias Dimensions = Pair<Int, Int>

fun coord_exists(graph: Graph, x: Int, y: Int): Boolean {
    return x in graph && y in graph[x].orEmpty()
}

var debug = false
fun log(message: String) {
    if (debug) println(message)
}

fun part1(dimensions: Dimensions, tree_coords: Graph): Int {
    var num_trees = 0

    val height = dimensions.first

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

fun part2(dimensions: Dimensions, tree_coords: Graph): Int {
    var num_squares = 0

    val height = dimensions.first
    val width = dimensions.second

    // Collection of C1 + C2s


    // For every Tree
    val found_squares = mutableSetOf<String>()
    tree_coords.forEach { row_ind, cols ->
        cols.forEach { col_idx ->
            // For this tree, check all other trees (In the Quadrant Ahead and Below)
            // For every tree found, check if the other two corners of that square exist

            val corner_1_x = row_ind
            val corner_1_y = col_idx

            // Example 2
            // C1 = (0,1)
            // C2 = (1, 4)  (Down 1, Over 3)
            // C3 = (4, 3) (Down 3, Over -1)
            // C4 = (0, 3) (Down -1, Over -3)

            // C3 = +DY -DX
            // C4 = -DY -DX

            /*
..#..
.....
#...#
.....
..#..

C1 = (0,2)
C2 = (2,4) (DX = 2, DY=2)
C3 = (4,2)
C4 = (2,0)

*/

            for (corner_2_x in row_ind..<height) {
                for (corner_2_y in col_idx..<width) {
                    if (corner_1_x == corner_2_x && corner_1_y == corner_2_y) continue
                    if (!coord_exists(tree_coords, corner_2_x, corner_2_y)) continue
                    log("CURR = ($corner_1_x, $corner_1_y) -> ($corner_2_x, $corner_2_y)")
                    // Check for distance between Corner 1 and Corner 2
                    // Check if Corner 3 + 4 exist
                    // Clockwise, C1 -> C2 -> C3 -> C4
                    // (0,2), (2,4), (4,2), (2,0)

                    // C1 + C2 Given
                    val dx = corner_2_x - corner_1_x
                    val dy = corner_2_y - corner_1_y

                    log("\tDX=$dx, DY=$dy")

                    val corner_3_x = corner_2_x + dy
                    val corner_3_y = corner_2_y - dx
                    val corner_4_x = corner_3_x - dx
                    val corner_4_y = corner_3_y - dy

                    if (
                        coord_exists(tree_coords, corner_3_x, corner_3_y)
                        && coord_exists(tree_coords, corner_4_x, corner_4_y)
                    ) {
                        // TODO: Check for duplicates
                        var square = arrayOf(
                            Pair(corner_1_x, corner_1_y),
                            Pair(corner_2_x, corner_2_y),
                            Pair(corner_3_x, corner_3_y),
                            Pair(corner_4_x, corner_4_y),
                        )
                        val square_id = square.sortedWith(compareBy({ it.first }, { it.second })).joinToString(",") { (a, b) -> "($a,$b)" }
                        log(square_id)
                        log(found_squares.toString())
                        if (square_id in found_squares) {
                            log("\t\tDUPLICATE")
                            continue
                        }
                        found_squares.add(square_id)
                        log("\t\tHIT -> ($corner_3_x, $corner_3_y) -> ($corner_4_x, $corner_4_y)")
                        num_squares += 1
                    } else {
                        log("\t\tMISS -> ($corner_3_x, $corner_3_y) -> ($corner_4_x, $corner_4_y)")
                    }
                }
            }
        }
    }

    return num_squares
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
    var test_cases = mapOf<String, Int>(
        "src/day03/part1_examples/example_1.txt" to 1,
        "src/day03/part1_examples/example_2.txt" to 1,
        "src/day03/part1_examples/example_3.txt" to 1,
        "src/day03/part1_examples/example_4.txt" to 1,
        "src/day03/part1_examples/example_5.txt" to 2,
        "src/day03/part1_examples/example_6.txt" to 2,
        "src/day03/part1_examples/example_7.txt" to 2,
        "src/day03/part1_examples/example_8.txt" to 2,
        "src/day03/part1_examples/example_9.txt" to 5,
        "src/day03/part1_examples/example_10.txt" to 30,
    )
//    test_cases.forEach { filepath, expected ->
//        val input = parseInput(filepath)
//        val actual = part1(input.first, input.second)
//        if (actual != expected) {
//            println("$filepath expected $expected but got $actual")
//        }
//    }

    val input = parseInput("src/day03/input.txt")
    var answer = part1(input.first, input.second)
//    println("Part 1: $answer")

    test_cases = mapOf(
        "src/day03/part2_examples/example_1.txt" to 1,
        "src/day03/part2_examples/example_2.txt" to 1,
        "src/day03/part2_examples/example_3.txt" to 1,
        "src/day03/part2_examples/example_4.txt" to 1,
    )

    test_cases.forEach { filepath, expected ->
        val input = parseInput(filepath)
        val actual = part2(input.first, input.second)
        if (actual != expected) {
            println("$filepath expected $expected but got $actual")
        }
    }

    answer = part2(input.first, input.second)
    println("Part 2: $answer")

}