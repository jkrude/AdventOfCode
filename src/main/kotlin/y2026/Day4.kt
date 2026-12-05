package y2026

import common.readFileLines
import kotlin.math.max

object Day4 {

    fun repeats(s: String, stride: Int): Boolean {
        for (initial in (0 until stride)) {
            var match: Char? = null
            // Is every k-th char the same
            for (j in initial..s.lastIndex step stride) {
                match?.let {
                    if (s[j] != '?' && s[j] != match) return false
                }
                if (s[j] != '?') match = s[j]
            }
        }
        return true
    }

    fun minInstructions(line: String): Int = line.toSet().minus('?').size.run {
        // this is the number of unique characters
        return if (this < 2) max(this, 1) // Only ? -> 1
        else (this..line.length).first { stride -> repeats(line, stride) } // line.length will always repeat
    }

    fun partOne(lines: List<String>): Long = lines.sumOf(::minInstructions).toLong()

    fun partTwo(lines: List<String>): Long = minInstructions(lines.joinToString(separator = "")).toLong()
}

fun main() {
    val input = readFileLines(4, 2026)
    println(Day4.partOne(input))
    println(Day4.partTwo(input))
}