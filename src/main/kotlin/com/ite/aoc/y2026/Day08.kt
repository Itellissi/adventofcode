package com.ite.aoc.y2026

import com.ite.aoc.AocDay
import com.ite.aoc.readFile
import kotlin.math.sqrt

data class Day08Input(
    val seed: String,
    val start: Long,
    val length: Int,
)

class Day08 : AocDay<Day08Input>(
    day = 8,
    year = 2026,
) {

    override fun part1(entries: Day08Input): String {
        var result = ""
        for (i in entries.start - 1..entries.start + entries.length - 2) {
            result += charAtSeed(entries.seed, i)
        }
        return result
    }


    override fun part2(entries: Day08Input): String = part1(
        entries.copy(
            start = entries.start + 100000000000000,
        )
    )

    fun charAtSeed(seed: String, idx: Long): Char {
        val step = stepNumber(seed.length.toLong(), idx)
        if (step == 0L) return seed[idx.toInt()]

        val nextStart = step - 1
        val currentStart = seed.length + (step * (step - 1)) / 2

        val nextIdx = nextStart + step - (idx - currentStart) - 1
        return charAtSeed(seed, nextIdx)
    }

    fun stepNumber(seedL: Long, i: Long): Long {
        if (i < seedL) return 0
        // i - seed = n (n + 1) / 2
        var lb = sqrt((2 * (i - seedL)).toDouble()).toLong() - 1
        while (i !in (seedL + (lb * (lb + 1)) / 2)..(seedL + (lb * (lb + 1)) / 2 + lb)) {
            lb++
        }
        return lb + 1
    }

    override fun convert(file: String): Day08Input = file.readFile()
        .lines()
        .let {
            Day08Input(
                seed = it[0].substring("Seed: ".length),
                start = it[1].substring("Password start: ".length).toLong(),
                length = it[2].substring("Password length: ".length).toInt(),
            )
        }
}


fun main() {
    Day08().solve()
}