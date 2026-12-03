package aoc2026

import kotlin.math.min

fun main() {
    val grid = generateSequence(::readLine).toList()

    fun countGrids(x: Int, y: Int): Int {
        var count = 0
        for (d in 1..<min(grid.size - x, grid.first().length - y)) {
            if (sequenceOf(grid[y][x], grid[y + d][x], grid[y][x + d], grid[y + d][x + d]).all { it == '#' }) {
                count++
            }
        }
        return count
    }

    val part1 = grid.flatMapIndexed { y, row -> row.mapIndexedNotNull { x, _ -> countGrids(x, y) } }.sum()
    println(part1)
}
