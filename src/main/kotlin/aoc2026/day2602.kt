package aoc2026

fun main() {
    val colors = "roygbv"
    val program = readln()

    var pos = 0
    var traveled = 0

    for (color in program) {
        val newColor = colors.indexOf(color)
        if (newColor > pos) {
            traveled += newColor - pos
        } else {
            traveled += colors.length - pos
            traveled += newColor
        }
        pos = newColor
    }

    println(traveled)

    val programColors = program.toMutableList()
    var traveled2 = 0
    var currColorIndex = 0

    while (programColors.isNotEmpty()) {
        val colorIndex = colors.indexOf(colors[currColorIndex])
        val bestNextColors = colors.substring(0, colorIndex + 1).reversed() + colors.substring(colorIndex+1).reversed()
        val nextColor = bestNextColors.first { it in programColors }

        currColorIndex = colors.indexOf(nextColor)
        traveled2 += colors.length - bestNextColors.indexOf(nextColor)
        programColors.removeAt(programColors.indexOf(nextColor))
    }

    println(traveled2)
}
