package y2026

import arrow.core.partially2
import common.algorithms.Search
import common.algorithms.Search.maxSteps
import common.extensions.mapInvoke
import common.extensions.whenMatches
import common.readFileText

typealias Button = (Day5.Microwave) -> Day5.Microwave

object Day5 {

    @JvmInline
    value class Microwave(val displayed: Int = 0) {

        fun append(a: Int): Microwave =
            if (displayed == 0) Microwave(a)
            else Microwave((displayed * 10 + a))

        infix operator fun times(a: Int) = Microwave(displayed * a)
        infix operator fun div(a: Int) = Microwave(displayed / a)
        fun replace(a: Char, b: Char) = Microwave(
            displayed.toString()
                .replace(a, b)
                .toInt()
        )

        fun oct() = Microwave(displayed.toString(radix = 8).toInt())
        fun bksp() = Microwave(displayed / 10)
    }


    fun parse(input: String): List<Button> =
        input.split(" ")
            .map { it.trim('[', ']') }
            .map { token ->
                token.whenMatches<Button> {
                    "oct" then { Microwave::oct }
                    "bksp" then { Microwave::bksp }
                    """(\d)""" then { (a) -> Microwave::append.partially2(a.toInt()) }
                    """\*(\d+)""" then { (a) -> Microwave::times.partially2(a.toInt()) }
                    """/(\d+)""" then { (a) -> Microwave::div.partially2(a.toInt()) }
                   """(\d)->(\d)""" then { (a, b) -> { m -> m.replace(a.single(), b.single()) } }
                }
            }

    fun setupMicrowaveSearch(input: String): Search.SearchBuilder<Microwave> {
        val availableButtons = parse(input)
        return Search
            .startingFrom(Microwave())
            .neighbors {
                // press any available button
                availableButtons.mapInvoke(it)
            }
    }

    fun partOne(input: String): Long =
        setupMicrowaveSearch(input).withSteps()
            .maxSteps(3)
            .executeBfs().visited
            .mapTo(mutableSetOf()) { (microwave, _) -> microwave.displayed }
            .sum()
            .toLong()

    fun partTwo(input: String): Long =
        setupMicrowaveSearch(input)
            .mapNeighbors { _, neighbors ->
                neighbors.filter { it.displayed < 10_000 }
            }
            .executeBfs().visited
            .mapTo(mutableSetOf()) { it.displayed }
            .sum()
            .toLong()

}

fun main() {
    val input = readFileText(5, 2026)
    println(Day5.partOne(input))
    println(Day5.partTwo(input))
}