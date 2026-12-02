package aoc2026

fun main() {
    var oldColorIndex = 0
    var traveled = 0
    val colors = "roygbvroygbv"

    for (newColor in readln()) {
        val newColorIndex = colors.indexOf(newColor)
        traveled += colors.indexOf(newColor, oldColorIndex + 1) - oldColorIndex
        oldColorIndex = newColorIndex
    }

    println(traveled)
 }
