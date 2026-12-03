package aoc2026

fun main() = generateSequence(::readLine).toList().let { grid ->
    fun squares(x: Int, y: Int): Pair<Int, Int>? {
        grid[y][x] == '#' || return null

        var p1 = 0
        var p2 = 0

        for (d in 1..<grid.size) for (d1 in 1..d) {
            val d2 = d - d1
            sequenceOf(d1 to d2, d1 - d2 to d2 + d1, -d2 to d1)
                .all { (dx, dy) -> y + dy in grid.indices && x + dx in grid.first().indices && grid[y + dy][x + dx] == '#' } || continue
            if (d2 == 0) p1++
            p2++
        }
        return p1 to p2
    }

    with(grid.flatMapIndexed { y, row -> row.mapIndexedNotNull { x, _ -> squares(x, y) } }) {
        println(sumOf { it.first })
        println(sumOf { it.second })
    }
}
