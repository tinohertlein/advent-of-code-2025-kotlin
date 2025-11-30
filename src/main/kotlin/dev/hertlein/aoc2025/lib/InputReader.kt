package dev.hertlein.aoc2025.lib

import com.google.common.io.Resources
import dev.hertlein.aoc2025.Day
import lombok.SneakyThrows
import java.nio.charset.StandardCharsets

object InputReader {
    fun readSampleInputFor(day: Day<*>): List<String> {
        return readInputFor(day, "sample")
    }

    fun readChallengeInputFor(day: Day<*>): List<String> {
        return readInputFor(day, "challenge")
    }

    @SneakyThrows
    private fun readInputFor(day: Day<*>, type: String): List<String> {
        val className = classNameOf(day)
        val filename = filenameFrom(className, type)
        return readInputFrom(filename)
    }

    private fun classNameOf(day: Day<*>): String {
        return day.javaClass.getSimpleName()
    }

    private fun filenameFrom(dayString: String, suffix: String): String {
        return "$dayString-$suffix.txt"
    }

    @SneakyThrows
    private fun readInputFrom(filename: String): List<String> {
        return Resources.toString(Resources.getResource(filename), StandardCharsets.UTF_8)
            .trim()
            .lineSequence()
            .toList()
    }
}
