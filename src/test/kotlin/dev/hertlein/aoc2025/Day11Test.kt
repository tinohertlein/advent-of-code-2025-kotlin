package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.lib.InputReader
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test


@DisplayName("Day11")
internal class Day11Test {
    private val day = Day11()

    @Nested
    internal inner class Units

    @Nested
    internal inner class Part1 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part1(InputReader.readInputFor(day, "sample-1"), Day.EMPTY)).isEqualTo(5L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part1(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(472L)
        }
    }

    @Nested
    internal inner class Part2 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part2(InputReader.readInputFor(day, "sample-2"), Day.EMPTY)).isEqualTo(2L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part2(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(526811953334940L)
        }
    }
}
