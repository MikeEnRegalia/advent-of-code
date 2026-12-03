package aoc2026

fun main() = with(generateSequence(::readLine).toList()) {
    var p1 = 0
    var p2 = 0

    for (y in indices) for (x in indices) {
        this[y][x] == '#' || continue

        for (d in 1..<size) for (d1 in 1..d) {
            val d2 = d - d1
            sequenceOf(d1 to d2, d1 - d2 to d, -d2 to d1)
                .all { (dx, dy) -> y + dy in indices && x + dx in indices && this[y + dy][x + dx] == '#' } || continue
            if (d2 == 0) p1++
            p2++
        }
    }

    println(p1)
    println(p2)
}
