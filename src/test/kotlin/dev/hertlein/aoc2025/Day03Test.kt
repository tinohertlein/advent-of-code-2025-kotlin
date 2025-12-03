package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.Day03.Banks
import dev.hertlein.aoc2025.lib.InputReader
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource


@DisplayName("Day03")
internal class Day03Test {
    private val day = Day03()

    @Nested
    internal inner class Units {

        @Nested
        internal inner class BatteryBank {

            @ParameterizedTest
            @CsvSource(
                "987654321111111,98",
                "811111111111119,89",
                "234234234234278,78",
                "818181911112111,92"
            )
            fun `should calculate maximum joltage for 2 batteries`(input: String, expected: String) {
                assertThat(Banks.Bank.of(input).maxJoltage(numberOfBatteriesToFind = 2)).isEqualTo(expected)
            }

            @ParameterizedTest
            @CsvSource(
                "987654321111111,987654321111",
                "811111111111119,811111111119",
                "234234234234278,434234234278",
                "818181911112111,888911112111"
            )
            fun `should calculate maximum joltage for 12 batteries`(input: String, expected: String) {
                assertThat(Banks.Bank.of(input).maxJoltage(numberOfBatteriesToFind = 12)).isEqualTo(expected)
            }
        }
    }

    @Nested
    internal inner class Part1 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part1(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(357)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part1(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(17524)
        }
    }

    @Nested
    internal inner class Part2 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part2(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(3121910778619L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part2(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(173848577117276L)
        }
    }
}
