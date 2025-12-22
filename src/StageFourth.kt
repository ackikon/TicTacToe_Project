fun makeMove(grid: MutableList<MutableList<String>>) {
	do {
		val (x, y) = readln().split(" ").map { it.toInt() }
		if (grid[x - 1][y - 1] == "X" || grid[x - 1][y - 1] == "O") {
			println("This cell is occupied! Choose another one!")
		}
		else {
			grid[x - 1][y - 1] = if (grid.sumOf { it.count { it == "X" } } >= grid.sumOf { it.count { it == "O" } }) "X" else "O"
			break
		}
	} while (true)
}