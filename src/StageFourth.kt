fun checkCoordinates(): List<Int> {
	do {
		val (x, y) = readln().split(" ").map { it.toIntOrNull() }
		if (x == null || y == null) println("You should enter numbers!")
		else if (x !in 1..3 || y !in 1..3) println("Coordinates should be from 1 to 3!")
		else return listOf(x, y)
	} while (true)
}
fun makeMove(grid: MutableList<MutableList<String>>) {
	do {
		val (x, y) = checkCoordinates()

		if (grid[x - 1][y - 1] == "X" || grid[x - 1][y - 1] == "O") println("This cell is occupied! Choose another one!")
		else {
			grid[x - 1][y - 1] =
				if (grid.sumOf { it.count { it == "X" } } >= grid.sumOf { it.count { it == "O" } }) "X" else "O"
			break
		}
	} while (true)

}