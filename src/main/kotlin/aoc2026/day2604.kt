package aoc2026

fun main() {
    fun scan(code: String): Int {
        loop@ for (l in 1..code.length) {
            for (x in 0..<l) {
                if (code.filterIndexed { i, _ -> i % l == x }.toSet().filter { it != '?' }.size > 1) {
                    continue@loop
                }
            }
            return l
        }
        throw Error()
    }

    val codes = generateSequence(::readlnOrNull).toList()
    println(codes.sumOf { scan(it) })
    println(scan(codes.joinToString("")))
}
