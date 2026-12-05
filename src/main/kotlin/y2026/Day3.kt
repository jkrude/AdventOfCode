package y2026

import common.extensions.Lists2D.getOrNull
import common.extensions.toCharList2D
import common.readFileLines


object Day3 {
    fun partOne(lines: List<String>): Long {

        // row -> columns where a tree is
        val grid = lines.toCharList2D()

        fun hasSquare(i: Int, j: Int, d: Int): Boolean =
            (grid.getOrNull(i, j) == '#')
                    && (grid.getOrNull(i, j + d) == '#')
                    && (grid.getOrNull(i + d, j) == '#')
                    && (grid.getOrNull(i + d, j + d) == '#')

        var count = 0L
        grid.indices.forEach { i ->
            grid[i].indices.forEach { j ->
                ((j + 1)..grid[i].lastIndex).forEach {
                    if (hasSquare(i, j, it - j)) count++
                }
            }

        }
        return count
    }

    fun partTwo(lines: List<String>): Long = TODO()
}

fun main() {
    val input = readFileLines(3, 2026)
    println(Day3.partOne(input))
    //println(Day3.partTwo(input))
}