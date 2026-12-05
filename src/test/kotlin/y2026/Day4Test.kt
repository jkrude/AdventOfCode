package y2026

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

internal class Day4Test {

    val testData = """
    rgbrgbrgbr
    ?rv
    o??v???y
    ??bg?v??
    ??b?????
    ???
    """.trimIndent().lines()

    @Test
    internal fun partOne() {
        assertEquals(16L, y2026.Day4.partOne(testData))
    }
    @Test
    internal fun partTwo() {
        assertEquals(16L,y2026.Day4.partTwo(testData))
    }
}