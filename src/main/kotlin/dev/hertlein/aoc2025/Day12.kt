package dev.hertlein.aoc2025

internal class Day12 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return Regions.of(inputLines).countRegionsFittingPresents()
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return 0L
    }

    data class Regions(val regions: List<Region>) {
        
        companion object {
            fun of(inputLines: List<String>): Regions {
                val regions = inputLines
                    .dropWhile { !it.contains("x") }
                    .map { Region.of(it) }
                return Regions(regions)
            }
        }

        fun countRegionsFittingPresents() = regions.count { region -> region.fitsPresents() }
    }

    data class Region(val width: Int, val length: Int, val presentShapesToFit: List<Int>) {

        companion object {
            fun of(input: String): Region {
                val (dimensions, presents) = input.split(": ")
                val (width, length) = dimensions.split('x').map { it.toInt() }
                return Region(width, length, presents.split(' ').map { it.toInt() })
            }
        }

        fun fitsPresents() = presentShapesToFit.sum() * 9 <= width * length
    }
}
