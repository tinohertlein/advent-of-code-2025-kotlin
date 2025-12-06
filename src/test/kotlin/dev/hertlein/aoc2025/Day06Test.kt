package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.lib.InputReader
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test


@DisplayName("Day06")
internal class Day06Test {
    private val day = Day06()

    @Nested
    internal inner class Units {

        @Nested
        internal inner class Worksheet {

            @Nested
            internal inner class Of {

                @Test
                fun `should create Worksheet`() {
                    val input = listOf("123 328", " 45 64 ", "  6 98 ", "*   +  ")

                    assertThat(Day06.Worksheet.of(input)).isEqualTo(
                        Day06.Worksheet(
                            listOf(
                                Day06.Worksheet.Problem(Day06.Worksheet.Operator.MULTIPLY, mutableListOf(123, 45, 6)),
                                Day06.Worksheet.Problem(Day06.Worksheet.Operator.ADD, mutableListOf(328, 64, 98))
                            )
                        )
                    )
                }
            }

            @Nested
            internal inner class OfInCephalopodMath {
                
                @Test
                fun `should create Worksheet in Cephalopod math`() {
                    val input = listOf("123 328", " 45 64 ", "  6 98 ", "*   +  ")

                    assertThat(Day06.Worksheet.ofInCephalopodMath(input)).isEqualTo(
                        Day06.Worksheet(
                            listOf(
                                Day06.Worksheet.Problem(Day06.Worksheet.Operator.MULTIPLY, mutableListOf(1, 24, 356)),
                                Day06.Worksheet.Problem(Day06.Worksheet.Operator.ADD, mutableListOf(369, 248, 8))
                            )
                        )
                    )
                }
            }
        }
    }

    @Nested
    internal inner class Part1 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part1(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(4277556L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part1(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(4805473544166L)
        }
    }

    @Nested
    internal inner class Part2 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part2(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(3263827L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part2(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(8907730960817L)
        }
    }
}
