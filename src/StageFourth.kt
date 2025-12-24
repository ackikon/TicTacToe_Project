fun checkCoordinates(): List<Int> {
	do {
		val list = readln().split(" ").map { it.toIntOrNull() }
		if (list.size != 2) println("You should enter only TWO numbers!")
		else if (list.contains(null)) println("You should enter numbers!")
		else if (list[0] !in 1..3 || list[1] !in 1..3) println("Coordinates should be from 1 to 3!")
		else return listOf(list[0]!!, list[1]!!)
	} while (true)
}

fun makeMove(grid: List<MutableList<String>>) {
	do {
		val (x, y) = checkCoordinates()

		if (grid[x - 1][y - 1] == "X" || grid[x - 1][y - 1] == "O") println("This cell is occupied! Choose another one!")
		else {
			grid[x - 1][y - 1] =
				if (grid.sumOf { it.count { it == "X" } } == 0 && grid.sumOf { it.count { it == "O" } } == 0) "X"
				else if (grid.sumOf { it.count { it == "X" } } <= grid.sumOf { it.count { it == "O" } }) "X" else "O"
			break
		}
	} while (true)
}