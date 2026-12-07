package com.ite.aoc.y2026

import com.ite.aoc.*
import kotlin.math.min

typealias Day03Input = List<List<Char>>

class Day03 : AocDay<Day03Input>(
    day = 3,
    year = 2026,
) {

    override fun part1(entries: Day03Input): Number {
        var sum = 0
        entries.forEachCell { i, j, c ->
            if (c == '#') {
                val maxDist = min(entries.size - i, entries[0].size - j) - 1
                for (di in 1..maxDist) {
                    val c1 = Position(i + di, j)
                    val c2 = Position(i, j + di)
                    val c3 = Position(i + di, j + di)
                    if (
                        c1.inRange(entries) && entries.atPos(c1) == '#'
                        && c2.inRange(entries) && entries.atPos(c2) == '#'
                        && c3.inRange(entries) && entries.atPos(c3) == '#'
                    ) {
                        sum++
                    }
                }
            }
        }
        return sum
    }

    override fun part2(entries: Day03Input): Number {
        var sum = 0
        entries.forEachCell { i, j, c ->
            if (c == '#') {
                val maxDist = min(entries.size - i, entries[0].size - j) - 1
                for (dj in entries.indices) {
                    for (di in 1..maxDist) {
                        val c1 = Position(i + di, j - dj)
                        val c2 = Position(i + dj, j + di)
                        val c3 = Position(i + di + dj, j + di - dj)
                        if (
                            c1.inRange(entries) && entries.atPos(c1) == '#'
                            && c2.inRange(entries) && entries.atPos(c2) == '#'
                            && c3.inRange(entries) && entries.atPos(c3) == '#'
                        ) {
                            sum++
                        }
                    }
                }
            }
        }
        return sum
    }

    override fun convert(file: String): Day03Input = file.mapLines { _, l -> l.toCharArray().toList() }
}

fun main() {
    Day03().solve()
}