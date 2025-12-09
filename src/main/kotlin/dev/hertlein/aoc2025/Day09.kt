package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.Day09.MovieTheater.Point

typealias Line = Pair<Point, Point>

class Day09 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return MovieTheater.of(inputLines).maxRedTileArea()
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return MovieTheater.of(inputLines).maxRedTileAreaWithinGreenTileArea()
    }

    data class MovieTheater(val redTiles: List<Point>) {

        companion object {
            fun of(inputLines: List<String>): MovieTheater {
                val redTiles = inputLines.map { line ->
                    val (x, y) = line.split(",")
                    Point(x.toInt(), y.toInt())
                }
                return MovieTheater(redTiles)
            }
        }

        fun maxRedTileArea(): Long = rectangles().maxOf { it.area() }

        fun maxRedTileAreaWithinGreenTileArea(): Long {
            val lines = lines()
            return rectangles()
                .filter { rectangle -> !rectangle.crossesWithAnyOf(lines) }
                .maxOf { it.area() }
        }

        private fun rectangles(): List<Rectangle> = redTiles
            .flatMap { tile1 ->
                val oppositeTiles = redTiles.subList(redTiles.indexOf(tile1) + 1, redTiles.size)
                oppositeTiles.map { tile2 -> tile1.rectangleWith(tile2) }
            }

        fun lines(): List<Line> = redTiles.zipWithNext() + (redTiles.last() to redTiles.first())

        data class Point(val x: Int, val y: Int) {
            fun rectangleWith(other: Point) = Rectangle.of(this, other)
        }

        data class Rectangle(val xMin: Int, val xMax: Int, val yMin: Int, val yMax: Int) {
            companion object {
                fun of(corner: Point, oppositeCorner: Point): Rectangle {
                    return Rectangle(
                        minOf(corner.x, oppositeCorner.x),
                        maxOf(corner.x, oppositeCorner.x),
                        minOf(corner.y, oppositeCorner.y),
                        maxOf(corner.y, oppositeCorner.y)
                    )
                }
            }

            fun area() = (xMax - xMin + 1).toLong() * (yMax - yMin + 1).toLong()

            fun crossesWithAnyOf(lines: List<Line>) = lines.any { line -> this.crossesWith(line) }

            private fun crossesWith(line: Line): Boolean {
                if (line.first.x <= xMin && line.second.x <= xMin) return false
                if (line.first.x >= xMax && line.second.x >= xMax) return false
                if (line.first.y <= yMin && line.second.y <= yMin) return false
                if (line.first.y >= yMax && line.second.y >= yMax) return false
                return true
            }
        }
    }
}
