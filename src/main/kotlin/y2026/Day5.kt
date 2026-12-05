package y2026

import arrow.core.partially2
import arrow.core.partially3
import common.algorithms.Search
import common.extensions.mapInvoke
import common.readFileText

typealias Button = (Day5.Microwave) -> Day5.Microwave

object Day5 {

    @JvmInline // value class means compiled it's just an int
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


    val rules = listOf<Pair<Regex, (MatchResult.Destructured) -> Button>>(
        Regex("oct")            to { _ -> Microwave::oct },
        Regex("bksp")           to { _ -> Microwave::bksp },
        Regex("""(\d+)""")      to { (a) -> Microwave::append.partially2(a.toInt()) },
        Regex("""\*(\d+)""")    to { (a) -> Microwave::times.partially2(a.toInt()) },
        Regex("""/(\d+)""")     to { (a) -> Microwave::div.partially2(a.toInt()) },
        Regex("""(\d)->(\d)""") to { (a, b) -> Microwave::replace.partially3(b.single()).partially2(a.single()) },
    )

    fun parse(input: String): List<Button> =
        input.split(" ")
            .map { it.trim('[', ']') }
            .map { s ->
                rules.firstNotNullOf { (regex, f) -> // use the first rule that applies
                    regex.matchEntire(s)?.destructured?.let { f(it) }
                }
            }


    fun partOne(input: String): Long {
        val available = parse(input)
        val seen = mutableSetOf<Int>()
        Search.startingFrom(Microwave() to 0)
            .neighbors { (m, step) ->
                if (step == 3) emptyList()
                else available.mapInvoke(m).map { it to (step + 1) }
            }.onEachVisit { (microwave, _) ->
                seen.add(microwave.displayed)
            }.executeBfs()

        return seen.sum().toLong()
    }

    fun partTwo(input: String): Long {
        val available = parse(input)
        val seen = mutableSetOf<Int>()
        Search.startingFrom(Microwave())
            .neighbors { m ->
                available.mapInvoke(m).filter { it.displayed < 10_000 }
            }.onEachVisit { microwave ->
                seen.add(microwave.displayed)
            }.executeBfs()

        return seen.sum().toLong()
    }
}

fun main() {
    val input = readFileText(5, 2026)
    println(Day5.partOne(input))
    println(Day5.partTwo(input))
}