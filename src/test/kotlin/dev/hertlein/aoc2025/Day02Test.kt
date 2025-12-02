package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.lib.InputReader
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test


@DisplayName("Day02")
internal class Day02Test {
    private val day = Day02()

    @Nested
    internal inner class Units {

        @Nested
        internal inner class IdRanges {

            @Nested
            internal inner class Of {
                @Test
                fun `should be created`() {
                    val actual = Day02.IdRanges.of(listOf("11-22,95-115,998-1012"))

                    assertThat(actual.ranges).isEqualTo(listOf(11L..22L, 95L..115L, 998L..1012L))
                }
            }

            @Nested
            internal inner class InvalidIdsRepeatedExactlyTwice {

                @Test
                fun `should find invalid ids`() {
                    val ranges = Day02.IdRanges.of(InputReader.readSampleInputFor(day))

                    assertThat(ranges.invalidIdsRepeatedExactlyTwice()).isEqualTo(
                        listOf(
                            11L,
                            22L,
                            99L,
                            1010L,
                            1188511885L,
                            222222L,
                            446446L,
                            38593859L
                        )
                    )
                }
            }

            @Nested
            internal inner class InvalidIdsRepeatedAtLeastTwice {

                @Test
                fun `should find invalid ids`() {
                    val ranges = Day02.IdRanges.of(InputReader.readSampleInputFor(day))

                    assertThat(ranges.invalidIdsRepeatedAtLeastTwice()).isEqualTo(
                        listOf(
                            11L,
                            22L,
                            99L,
                            111L,
                            999L,
                            1010L,
                            1188511885L,
                            222222L,
                            446446L,
                            38593859,
                            565656,
                            824824824,
                            2121212121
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
            assertThat(day.part1(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(1227775554L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part1(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(31000881061L)
        }
    }

    @Nested
    internal inner class Part2 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part2(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(4174379265L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part2(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(46769308485L)
        }
    }
}