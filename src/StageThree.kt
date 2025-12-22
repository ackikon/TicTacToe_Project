fun checkWinner(value: List<String>, list: List<List<String>>): List<String> {
    val result = mutableListOf<String>()
    value.forEach {
        it.run {
            if (list[0][0] == this && list[1][1] == this && list[2][2] == this) result.add(this) // Diagonal
            if (list[2][0] == this && list[1][1] == this && list[0][2] == this) result.add(this) // Diagonal
            if (list[0][0] == this && list[0][1] == this && list[0][2] == this) result.add(this) // First Row
            if (list[1][0] == this && list[1][1] == this && list[1][2] == this) result.add(this) // Second Row
            if (list[2][0] == this && list[2][1] == this && list[2][2] == this) result.add(this) // Third Row
            if (list[0][0] == this && list[1][0] == this && list[2][0] == this) result.add(this) // First Column
            if (list[0][1] == this && list[1][1] == this && list[2][1] == this) result.add(this) // Second Column
            if (list[0][2] == this && list[1][2] == this && list[2][2] == this) result.add(this) // Third Column
        }
    }
    return result
}

fun main() {
    // input: XXXOOO_O_
    val list = readln().uppercase().split("").toMutableList()
        .also {
            it.removeFirst()
            it.removeLast()
        }.withIndex()
        .groupBy { it.index / 3 }
        .map { it -> it.value.map { it.value } }

    println("---------")
    println("| ${list[0][0]} ${list[0][1]} ${list[0][2]} |")
    println("| ${list[1][0]} ${list[1][1]} ${list[1][2]} |")
    println("| ${list[2][0]} ${list[2][1]} ${list[2][2]} |")
    println("---------")

    val mutableList: MutableList<MutableList<String>> = mutableListOf(list[0].toMutableList(), list[1].toMutableList(), list[2].toMutableList())
    makeMove(mutableList)

    println("---------")
    println("| ${mutableList[0][0]} ${mutableList[0][1]} ${mutableList[0][2]} |")
    println("| ${mutableList[1][0]} ${mutableList[1][1]} ${mutableList[1][2]} |")
    println("| ${mutableList[2][0]} ${mutableList[2][1]} ${mutableList[2][2]} |")
    println("---------")

    val result = checkWinner(listOf("X", "O"), list)
    println(result)
    println(
        if (result.contains("X") && result.contains("O")) "Impossible"
        else if (result.contains("X")) "X wins"
        else if (result.contains("O")) "O wins"
        else if (list[0].contains("_") || list[1].contains("_") || list[2].contains("_")) "Game not finished"
        else "Draw"
    )
}

