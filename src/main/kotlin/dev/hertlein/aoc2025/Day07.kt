package dev.hertlein.aoc2025

typealias Height = Int

internal class Day07 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return Manifold.of(inputLines).countSplits()
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return Manifold.of(inputLines).countTimelines()
    }

    data class Manifold(val height: Height, val start: Position, val splitterPositions: Set<Position>) {

        companion object {
            fun of(input: List<String>): Manifold {
                val splitterPositions = mutableSetOf<Position>()
                var start: Position? = null

                input.forEachIndexed { y, row ->
                    row.forEachIndexed { x, column ->
                        if (column == 'S') {
                            start = Position(x, y)
                        }
                        if (column == '^') {
                            splitterPositions.add(Position(x, y))
                        }
                    }
                }
                return Manifold(input.size, start!!, splitterPositions)
            }
        }

        fun countSplits(beam: Position = start, cache: MutableSet<Position> = mutableSetOf()): Int {
            if (cache.contains(beam)) {
                return 0
            }

            val next = beam.down()
            return if (splitterPositions.contains(next)) {
                1 + countSplits(next.left(), cache) + countSplits(next.right(), cache)
            } else if (next.y < height) {
                countSplits(next, cache)
            } else {
                0
            }.also { cache.add(beam) }
        }

        fun countTimelines(beam: Position = start, cache: MutableMap<Position, Long> = mutableMapOf()): Long {
            if (cache.containsKey(beam)) {
                return cache[beam]!!
            }
            
            val next = beam.down()
            return if (splitterPositions.contains(next)) {
                countTimelines(next.left(), cache) + countTimelines(next.right(), cache)
            } else if (next.y < height) {
                countTimelines(next, cache)
            } else {
                1
            }.also { cache[beam] = it }
        }

        data class Position(val x: Int, val y: Int) {
            fun down() = Position(x, y + 1)
            fun left() = Position(x - 1, y)
            fun right() = Position(x + 1, y)
        }
    }
}
