package y2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

internal class Day3Test {

    @Test
    internal fun partOne() {
        val t1 = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent().lines()
        assertEquals(1L, y2026.Day3.partOne(t1))
    }
    @Test
    internal fun partTwo() {
        val tests = listOf(
            1 to """
                #...#
                .....
                .....
                .....
                #...#
            """.trimIndent().lines(),
            1 to """
                .#...
                ....#
                .....
                #....
                ...#.
            """.trimIndent().lines(),
            1 to """
                ..#..
                .....
                #...#
                .....
                ..#..
            """.trimIndent().lines(),
            1 to """
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
            """.trimIndent().lines(),
            6 to """
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
            """.trimIndent().lines(),
            6 to """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
            """.trimIndent().lines(),
            5 to """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """.trimIndent().lines()

        )
        for ((expected, input) in tests) {
            assertEquals(expected,y2026.Day3.partTwo(input))
        }
    }
}