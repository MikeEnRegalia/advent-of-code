package aoc2026

fun main() = with(generateSequence(::readLine).toList()) {
    println(flatMapIndexed { y, row ->
        row.flatMapIndexed { x, c ->
            (1..<size).flatMap { d ->
                (1..d).mapNotNull {
                    val d2 = d - it
                    sequenceOf(0 to 0, it to d2, it - d2 to d, -d2 to it)
                        .all { (dx, dy) -> y + dy in indices && x + dx in indices && this[y + dy][x + dx] == '#' }
                }
            }
        }
    }.count { it })
}
