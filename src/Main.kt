fun listUpdater(grid: List<List<String>>): List<List<String>> {
    val newGrid = grid.toMutableList()
    return newGrid.toList()
}

fun main() {
    val grid:List<List<String>> = listOf(
        listOf(" ", " ", " "),
        listOf(" ", " ", " "),
        listOf(" ", " ", " ")
    )

    printGrid(grid)

    game@ while (true) {
        val gameGrid = listOf(grid[0].toMutableList(), grid[1].toMutableList(), grid[2].toMutableList())
        repeat(9) {
            makeMove(gameGrid) // stage 4
            printGrid(gameGrid) // stage 2

            val result = checkWinner(listOf("X", "O"), gameGrid) // Stage 3
            if (result.contains("X")) {
                println("X wins")
                break@game
            }
            else if (result.contains("O")) {
                println("O wins")
                break@game
            }
        }
        println("Draw")
        break
    }

/* stage 1 below xD */

/*
    val builder = StringBuilder("")
    builder.append("X")
    val grid: List<List<String>> = listOf(listOf("a", "b", "c"), listOf("z", "x", "c"), listOf("q", "w", "e"))
    println(grid[0][0])
    println(grid[1][1])
    println(grid[2][2])
    val mutableGrid: MutableList<MutableList<String>> = mutableListOf(grid[0].toMutableList(), grid[1].toMutableList(), grid[2].toMutableList())

    var i = 0
    while (i < 9) {
        val (xCoordinate, yCoordinate) = readln().split(" ").map { it.toInt() }
        // Type the check for empty slot (in separate function)
        mutableGrid[xCoordinate-1][yCoordinate-1] = if (i % 2 == 0) "X" else "O"
        i++
    }
    println(mutableGrid)

*/
}