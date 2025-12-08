package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.lib.InputReader
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test


@DisplayName("Day08")
internal class Day08Test {
    private val day = Day08()

    @Nested
    internal inner class Units {

        @Nested
        internal inner class JunctionBoxes {

            @Nested
            internal inner class Of {

                @Test
                fun `should create boxes`() {
                    val expected = Day08.JunctionBoxes(listOf(Day08.JunctionBoxes.Box(162, 817, 812), Day08.JunctionBoxes.Box(57, 618, 57)))

                    val actual = Day08.JunctionBoxes.of(listOf("162,817,812", "57,618,57"))

                    assertThat(actual).isEqualTo(expected)
                }
            }

            @Nested
            internal inner class Circuits {

                @Test
                fun `should find all circuits`() {
                    val actual = Day08.JunctionBoxes.of(InputReader.readSampleInputFor(day)).circuits(10)

                    assertThat(actual).hasSize(11)
                    assertThat(actual.count { it.size() == 5 }).isEqualTo(1)
                    assertThat(actual.count { it.size() == 4 }).isEqualTo(1)
                    assertThat(actual.count { it.size() == 2 }).isEqualTo(2)
                    assertThat(actual.count { it.size() == 1 }).isEqualTo(7)
                }
            }

            @Nested
            internal inner class LastBoxesCreatingSingleCircuit {

                @Test
                fun `should find last 2 boxes creating single circuit `() {
                    val actual = Day08.JunctionBoxes.of(InputReader.readSampleInputFor(day)).lastBoxesCreatingSingleCircuit()

                    val expected = Day08.JunctionBoxes.Box(216, 146, 977) to Day08.JunctionBoxes.Box(117, 168, 530)

                    assertThat(actual).isEqualTo(expected)
                }
            }
        }
    }

    @Nested
    internal inner class Part1 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part1(InputReader.readSampleInputFor(day), 10)).isEqualTo(40)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part1(InputReader.readChallengeInputFor(day), 1_000)).isEqualTo(117000)
        }
    }

    @Nested
    internal inner class Part2 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part2(InputReader.readSampleInputFor(day), 1)).isEqualTo(25272L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part2(InputReader.readChallengeInputFor(day), 1)).isEqualTo(8368033065L)
        }
    }
}
