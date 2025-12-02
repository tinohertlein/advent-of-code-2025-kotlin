package dev.hertlein.aoc2025

typealias IdRange = LongRange
typealias Id = Long

internal class Day02 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return IdRanges.of(inputLines).invalidIdsRepeatedExactlyTwice().sum()
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return IdRanges.of(inputLines).invalidIdsRepeatedAtLeastTwice().sum()
    }

    data class IdRanges(val ranges: List<IdRange>) {

        companion object {
            fun of(input: List<String>): IdRanges {
                val ranges = input
                    .first()
                    .split(",")
                    .map { range ->
                        val (firstId, lastId) = range.split("-")
                        IdRange(firstId.toLong(), lastId.toLong())
                    }
                return IdRanges(ranges)
            }
        }

        fun invalidIdsRepeatedExactlyTwice(): List<Id> {
            val invalidIds = mutableListOf<Id>()

            ranges.forEach { range ->
                for (id in range) {
                    val idString = id.toString()
                    if (idString.length % 2 == 0) {
                        val (firstHalf, secondHalf) = idString.chunked(idString.length / 2)
                        if (firstHalf == secondHalf) {
                            invalidIds.add(id)
                        }
                    }
                }
            }
            return invalidIds
        }

        fun invalidIdsRepeatedAtLeastTwice(): List<Id> {
            val invalidIds = mutableListOf<Id>()

            ranges.forEach { range ->
                for (id in range) {
                    val idString = id.toString()
                    val minChunkSize = 1
                    val maxChunkSize = idString.length / 2

                    for (chunkSize in minChunkSize..maxChunkSize) {
                        val chunks = idString.chunked(chunkSize)
                        if (chunks.distinct().count() == 1) {
                            invalidIds.add(id)
                            break
                        }
                    }
                }
            }
            return invalidIds
        }
    }
}
