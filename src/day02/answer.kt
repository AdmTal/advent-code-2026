package day02

import java.io.File

fun part1(program: String): Int {
    val waypoints = "roygbv".toList()
    val num_waypoints = waypoints.count()
    var curr = 1  // Pos after first R

    val instructions = program.toMutableList()
    while (instructions.isNotEmpty()) {
        val next_color = instructions.removeAt(0)
        while (waypoints[curr % num_waypoints] != next_color) {
            curr += 1
        }
        curr += 1
    }

    return curr - 1
}

fun part2(program: String): String {
    var new_program = ""
    val instructions = program.toMutableList()
    val waypoints = "roygbv".toList()
    val num_waypoints = waypoints.count()
    var curr = 1  // Pos after first R
    val best_lookup = mapOf<String, List<Char>>(
        "r" to "vbgyor".toList(),
        "o" to "rvbgyo".toList(),
        "y" to "orvbgy".toList(),
        "g" to "yorvbg".toList(),
        "b" to "gyorvb".toList(),
        "v" to "bgyorv".toList(),
    )
    while (instructions.isNotEmpty()) {
        // Must find next best color from here
        // From CURR + INSTRUCTIONS -- find the BEST
        val curr_letter = waypoints[curr % num_waypoints]
        val best_ranked = best_lookup[curr_letter.toString()]?.toMutableList() ?: continue
        while (best_ranked.isNotEmpty()) {
            val next_candidate = best_ranked.removeAt(0)
            if (instructions.remove(next_candidate)) {
                // The next candidate was found, awesome
                new_program += next_candidate
                break
            }
        }
    }
    return new_program
}

fun parseInput(path: String): String {
    return File(path).readLines()[0]
}

fun main() {
    println("Part 1")
    println("Sample 1: " + part1("obbvb"))
    println("Sample 2: " + part1("roygbv"))
    println("Sample 3: " + part1("vbgyor"))
    println("Sample 4: " + part1("vvvvvv"))

    val input = parseInput("src/day02/input.txt")
    println("Input: " + part1(input))

    println("")
    println("Part 2")
    println("Sample 1: " + part2("rybryb").equals("rrbbyy"))
    println("Sample 1: " + part1(part2("rybryb")))
    println("Sample 2: " + part2("vrvbvg").equals("rvvvbg"))
    println("Sample 2: " + part1(part2("vrvbvg")))
    println("Sample 3: " + part1(part2("groovyyoyo")))
    println("Sample 4: " + part1(part2("roygbvroygbvroygbv")))

    println("Input: " + part1(part2(input)))


}