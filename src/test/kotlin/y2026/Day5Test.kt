package y2026

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

internal class Day5Test {

    val testData = "[9] [*9] [/2] [1->9] [oct] [bksp]"

    @Test
    internal fun partOne() {
        assertEquals(3, Day5.Microwave().append(3).displayed)
        assertEquals(33, Day5.Microwave().append(3).append(3).displayed)

        assertEquals(0, (Day5.Microwave() * 11).displayed)
        assertEquals(1353, (Day5.Microwave(123) * 11).displayed)

        assertEquals(16, (Day5.Microwave(118) / 7).displayed)
        assertEquals(2, (Day5.Microwave(16) / 7).displayed)
        assertEquals(0, (   Day5.Microwave(6) / 7).displayed)

        assertEquals(808, Day5.Microwave(101).replace('1', '8').displayed)

        assertEquals(173, Day5.Microwave(123).oct().displayed)
        assertEquals(255, Day5.Microwave(173).oct().displayed)

        assertEquals(0, Day5.Microwave(0).bksp().displayed)
        assertEquals(0, Day5.Microwave(1).bksp().displayed)
        assertEquals(1, Day5.Microwave(10).bksp().displayed)
        assertEquals(2, Day5.Microwave(26).bksp().displayed)


        assertEquals(4268L, y2026.Day5.partOne(testData))
    }

    @Test
    internal fun partTwo() {
        assertEquals(35332647L,y2026.Day5.partTwo(testData))
    }
}