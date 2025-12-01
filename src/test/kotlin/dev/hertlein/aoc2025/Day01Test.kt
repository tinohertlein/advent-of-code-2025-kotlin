package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.Day01.Dial
import dev.hertlein.aoc2025.lib.InputReader
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test


@DisplayName("Day01")
internal class Day01Test {
    private val day = Day01()

    @Nested
    internal inner class Units {

        @Nested
        @DisplayName("Dial")
        internal inner class DialTest {

            @Test
            fun `should ne created`() {
                val actual = Dial.of(listOf("L68", "L30", "R48"))

                assertThat(actual).isEqualTo(
                    Dial(
                        position = 50,
                        password = 0,
                        rotations = listOf(
                            Dial.Rotation(Dial.Direction.LEFT, 68),
                            Dial.Rotation(Dial.Direction.LEFT, 30),
                            Dial.Rotation(Dial.Direction.RIGHT, 48)
                        )
                    )
                )
            }
        }
    }

    @Nested
    internal inner class Part1 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part1(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(3)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part1(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(1086)
        }
    }

    @Nested
    internal inner class Part2 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part2(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(6)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part2(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(6268)
        }
    }
}
