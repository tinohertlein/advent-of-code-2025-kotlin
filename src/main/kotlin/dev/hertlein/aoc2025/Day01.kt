package dev.hertlein.aoc2025

typealias Position = Int
typealias Password = Int
typealias Distance = Int

internal class Day01 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return Dial.of(inputLines).run {
            executeRotations()
            password
        }
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return Dial.of(inputLines).run {
            executeRotations()
            password0x434C49434B
        }
    }

    data class Dial(
        var position: Position = START_POSITION,
        var password: Password = 0,
        var password0x434C49434B: Password = 0,
        val rotations: List<Rotation> = emptyList()
    ) {

        companion object {
            private const val SIZE = 100
            private const val START_POSITION = 50

            fun of(input: List<String>): Dial {
                return Dial(rotations = input.map { Rotation.of(it) })
            }
        }

        fun executeRotations() {
            rotations.forEach { rotation ->
                repeat(rotation.distance) {
                    rotate(rotation.direction)
                    if (isPositionZero()) {
                        password0x434C49434B += 1
                    }
                }
                if (isPositionZero()) {
                    password += 1
                }
            }
        }

        private fun rotate(direction: Direction) {
            if (direction.isLeft()) {
                rotateLeft()
            }
            if (direction.isRight()) {
                rotateRight()
            }
            position %= SIZE
        }

        private fun rotateRight() {
            position += 1
        }

        private fun rotateLeft() {
            position -= 1
        }

        private fun isPositionZero(): Boolean = position == 0

        enum class Direction {
            LEFT, RIGHT;

            companion object {
                fun of(value: Char): Direction {
                    return when (value) {
                        'L' -> LEFT
                        'R' -> RIGHT
                        else -> throw IllegalArgumentException("Invalid direction: $value")
                    }
                }
            }

            fun isLeft() = this == LEFT
            fun isRight() = this == RIGHT
        }

        data class Rotation(val direction: Direction, val distance: Distance) {

            companion object {
                fun of(value: String): Rotation {
                    return Rotation(Direction.of(value[0]), value.substring(1).toInt())
                }
            }
        }
    }
}
