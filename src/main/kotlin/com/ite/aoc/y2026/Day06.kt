package com.ite.aoc.y2026

import com.ite.aoc.*
import com.ite.aoc.AocUtils.Directions
import kotlin.math.sqrt

typealias Day06Input = Map<Int, MutableList<Int>>

class Day06 : AocDay<Day06Input>(
    day = 6,
    year = 2026,
) {

    override fun part1(entries: Day06Input): Number {
        val grid = buildGridCandidate(entries)

        return grid[grid.size / 2][grid[0].size / 2]
    }

    override fun part2(entries: Day06Input): String {
        var grid = buildGridCandidate(entries)

        var target1 = Position(47, 30)
        var pos1 = Position(0, 0)
        var pos2 = Position(0, 0)
        var res = Position(0, 0)


        repeat(4) {
            grid.forEachCell { i, j, v ->
                when (v) {
                    1 -> pos1 = Position(i, j)
                    2 -> pos2 = Position(i, j)
                    2026 -> res = Position(i, j)
                }
            }
            var vect = target1 - pos1
            pos2 = vect + pos2
            res += vect

            if (pos2 == Position(29, 59)) {
                return "${res.first},${res.second}"
            }
            grid = grid.rotateGridClockwise()
        }
        return "0"
    }

    override fun convert(file: String): Day06Input = mutableMapOf<Int, MutableList<Int>>()
        .also { s ->
            file.mapLines { _, l -> l.split("-") }
                .forEach {
                    val lInt = it[0].toInt()
                    it[1].split(",").forEach { r ->
                        val rInt = r.toInt()
                        val rl = s.computeIfAbsent(rInt, { mutableListOf() })
                        val ll = s.computeIfAbsent(lInt, { mutableListOf() })
                        rl += lInt
                        ll += rInt
                    }
                }
        }


    private fun buildGridCandidate(
        entries: Day06Input
    ): List<List<Int>> {
        val edges = entries.filter { it.value.size == 2 }
        val dimension = sqrt(entries.size.toDouble()).toInt()
        val grid = dimension.createGrid { -1 }
        grid[0][0] = edges.keys.first()

        val filled = mutableSetOf<Int>()
        fillGridBorders(grid, entries, filled)

        grid.forEachPosition { pos, i ->
            val neighbors = entries[i]!!.filter { !filled.contains(it) }
            arrayOf(pos.plus(Directions.E), pos.plus(Directions.S), pos.plus(Directions.W), pos.plus(Directions.N))
                .filter { it.inRange(grid) }
                .filter { grid.atPos(it) == -1 }
                .forEachIndexed { index, next ->
                    grid[next.first][next.second] = neighbors[index]
                    filled += neighbors[index]
                }
            //            grid.printGrid(" ")
        }
        return grid
    }

    private fun fillGridBorders(
        grid: MutableList<MutableList<Int>>,
        entries: Map<Int, MutableList<Int>>,
        filled: MutableSet<Int>
    ) {
        var pos = Position(0, 0)
        filled += grid.atPos(pos)
        arrayOf(Directions.E, Directions.S, Directions.W, Directions.N).forEach { dir ->
            do {
                if (pos.plus(dir) == Position(0, 0)) break
                val neighbors = entries[grid.atPos(pos)]!!
                    .filter { !filled.contains(it) }
                    .filter { entries[it]!!.size < 4 }
                val candidate = neighbors.first()
                filled += candidate
                pos = pos.plus(dir)
                grid[pos.first][pos.second] = candidate
            } while (pos.plus(dir).inRange(grid))
//            grid.printGrid(" ")
//            println()
        }
    }
}

fun main() {
    Day06().solve()
}