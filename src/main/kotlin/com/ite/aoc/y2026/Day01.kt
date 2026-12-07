package com.ite.aoc.y2026

import com.ite.aoc.AocDay
import com.ite.aoc.mapLines

typealias Day01Input = List<Int>

class Day01 : AocDay<Day01Input>(
    day = 1,
    year = 2026,
) {
    override fun part1(entries: Day01Input): Number {
        return entries.groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .map { it.key }
            .take(3)
            .fold(1, { acc, i -> acc * i })
    }

    override fun part2(entries: Day01Input): Number {
        return entries.groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { -it.value }
            .map { it.key }
            .take(3)
            .fold(1, { acc, i -> acc * i })
    }

    override fun convert(file: String): Day01Input =
        file.mapLines { _, l ->
            l.toInt()
        }
}

fun main() {
    Day01().solve()
}