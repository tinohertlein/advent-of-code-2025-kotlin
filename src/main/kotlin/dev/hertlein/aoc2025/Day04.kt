package dev.hertlein.aoc2025

internal class Day04 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return Grid.of(inputLines).numberOfAccessibleRolls()
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return Grid.of(inputLines).numberOfRemovableRolls()
    }

    data class Grid(val rolls: Set<Coordinate>) {

        companion object {

            const val MAX_ACCESSIBLE_ROLLS_BY_FORKLIFT = 3

            fun of(inputLines: List<String>): Grid {
                val rollCoordinates = mutableSetOf<Coordinate>()
                for ((x, line) in inputLines.withIndex()) {
                    for ((y, char) in line.withIndex()) {
                        if (char == '@') {
                            rollCoordinates.add(Coordinate(x, y))
                        }
                    }
                }
                return Grid(rollCoordinates)
            }
        }

        fun numberOfAccessibleRolls(): Int {
            return accessible(rolls).size
        }

        fun numberOfRemovableRolls(): Int {
            val rollsLeft = rolls.toMutableSet()

            while (true) {
                val accessibleRolls = accessible(rollsLeft)
                if (accessibleRolls.isEmpty()) {
                    return rolls.size - rollsLeft.size
                }
                rollsLeft.removeAll(accessibleRolls.toSet())
            }
        }

        private fun accessible(rolls: Set<Coordinate>): List<Coordinate> {
            return rolls.filter { roll ->
                roll.adjacentCoordinates()
                    .count { it in rolls } <= MAX_ACCESSIBLE_ROLLS_BY_FORKLIFT
            }
        }

        data class Coordinate(val x: Int, val y: Int) {

            fun adjacentCoordinates(): List<Coordinate> {
                return listOf(
                    Coordinate(x - 1, y),
                    Coordinate(x + 1, y),
                    Coordinate(x, y - 1),
                    Coordinate(x, y + 1),
                    Coordinate(x - 1, y - 1),
                    Coordinate(x + 1, y + 1),
                    Coordinate(x + 1, y - 1),
                    Coordinate(x - 1, y + 1)
                ).filter { x >= 0 && y >= 0 }
            }
        }
    }
}
