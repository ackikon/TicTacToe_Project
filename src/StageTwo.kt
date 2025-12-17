fun main() {
    val list = readln().split("").toMutableList()
        .also {
            it.removeFirst()
            it.removeLast()
        }.map { it[0] }.toMutableList()

    println(list)

    println("---------")
    println("| ${list[0]} ${list[1]} ${list[2]} |")
    println("| ${list[3]} ${list[4]} ${list[5]} |")
    println("| ${list[6]} ${list[7]} ${list[8]} |")
    println("---------")
}