package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.lib.InputReader
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource


@DisplayName("Day09")
internal class Day09Test {
    private val day = Day09()

    @Nested
    internal inner class Units {

        @Nested
        internal inner class Rectangle {

            @Nested
            internal inner class Area {

                @ParameterizedTest
                @CsvSource("2-5,9-7,24", "7-1,11-7,35", "7-3,2-3,6", "2-5,11-1,50")
                fun `should calculate the area between two points forming a rectangle`(xy1: String, xy2: String, expected: Long) {
                    val (x1, y1) = xy1.split("-").map(String::toInt)
                    val (x2, y2) = xy2.split("-").map(String::toInt)
                    val point1 = Day09.MovieTheater.Point(x1, y1)
                    val point2 = Day09.MovieTheater.Point(x2, y2)
                    val rectangle = point1.rectangleWith(point2)

                    val actual = rectangle.area()

                    assertThat(actual).isEqualTo(expected)
                }
            }

            @Nested
            internal inner class CrossesWithAnyOf {

                @ParameterizedTest
                @CsvSource("7-1,11-7,true", "7-3,2-3,false", "2-5,11-1,true", "7-3,11-1,false", "9-7,9-5,false", "9-5,2-3,false")
                fun `should detect crossings of lines and rectangles`(pos1: String, pos2: String, expected: Boolean) {
                    val theater = Day09.MovieTheater.of(InputReader.readSampleInputFor(day))
                    val (x1, y1) = pos1.split("-").map(String::toInt)
                    val (x2, y2) = pos2.split("-").map(String::toInt)
                    val point1 = Day09.MovieTheater.Point(x1, y1)
                    val point2 = Day09.MovieTheater.Point(x2, y2)
                    val rectangle = point1.rectangleWith(point2)
                    val lines = theater.lines()

                    assertThat(rectangle.crossesWithAnyOf(lines)).isEqualTo(expected)
                }
            }
        }
    }

    @Nested
    internal inner class Part1 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part1(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(50L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part1(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(4772103936L)
        }
    }

    @Nested
    internal inner class Part2 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part2(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(24L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part2(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(1529675217L)
        }
    }
}
