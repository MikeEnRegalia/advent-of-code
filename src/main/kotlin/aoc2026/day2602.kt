package aoc2026

fun main() {
    val input = readln()
    val colors = "roygbvroygbv"

    with (input) {
        var i = 0
        var d = 0

        forEach {
            d += colors.indexOf(it, i + 1) - i
            i = colors.indexOf(it)
        }

        println(d)
    }

    with (input.toMutableList()) {
        var i = 0
        var d = 0

        while (true) {
            val options = colors.substring(i, i + 6)
            val c = options.firstOrNull { it in this } ?: break

            i = colors.indexOf(c)
            d += 6 - options.indexOf(c)
            this -= c
        }

        println(d)
    }
}
