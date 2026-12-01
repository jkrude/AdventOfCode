package y2026

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

internal class Day1Test {

    val testData = """
    57
    57
    55
    57
    76
    78
    57
    45
    43
    78
    43
    76
    43
    78
    57
    45
    57
    76
    43
    43
    76
    """.trimIndent().lines()

    @Test
    internal fun partOne() {
        assertEquals(186276L, y2026.Day1.partOne(testData))
    }
    @Test
    internal fun partTwo() {
        assertEquals(193050L,y2026.Day1.partTwo(testData))
    }
}