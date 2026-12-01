package y2026

import common.extensions.productOf
import common.extensions.takeMaxKBy
import common.extensions.takeMinKBy
import common.readFileLines

object Day1 {

    private fun List<String>.occurrences() = map { it.toLong() }.groupingBy { it }.eachCount().entries

    fun partOne(lines: List<String>): Long = lines.occurrences().takeMaxKBy(3) { it.value }.productOf { it.key }
    fun partTwo(lines: List<String>): Long = lines.occurrences().takeMinKBy(3) { it.value }.productOf { it.key }
}

fun main() {
    val input = readFileLines(1, 2026)
    println(Day1.partOne(input))
    println(Day1.partTwo(input))
}