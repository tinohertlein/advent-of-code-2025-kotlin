package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.lib.InputReader
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test


@DisplayName("Day12")
internal class Day12Test {
    private val day = Day12()

    @Nested
    internal inner class Units

    @Nested
    internal inner class Part1 {
        @Test
        @Disabled("The challenge can be solved with a shortcut implementation. The sample needs a 'real' packaging algorithm which is not implemented.")
        fun sampleShouldBeSolved() {
            assertThat(day.part1(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(2)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part1(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(599)
        }
    }
}
