class Game {
    class Location(var x: Int, var y: Int, val width: Int, val height: Int) {
        fun update(dx: Int, dy: Int) {
            x = (x + dx + width) % width
            y = (y + dy + height) % height
        }
    }

    private val width = 4
    private val height = 4
    private val location = Location(0, 0, width, height)
    private val map = Array(width) { arrayOfNulls<String>(height) }

    private val north: () -> Unit = { location.update(0, -1) }
    private val south: () -> Unit = { location.update(0, 1) }
    private val east: () -> Unit = { location.update(1, 0) }
    private val west: () -> Unit = { location.update(-1, 0) }

    var isRunning = true

    private val end: () -> Unit = {
        println("Game over.")
        isRunning = false
    }

    init {
        map[0][0] = "You are in a dark forest."
        map[1][0] = "You are at the edge of a river."
        map[2][0] = "You see a tall mountain."
        map[3][0] = "You are at a desert."
        map[0][1] = "You are in a sunny meadow."
        map[1][1] = "You are in a cave."
        map[2][1] = "You are on a bridge."
        map[3][1] = "You are in a village."
        map[0][2] = "You are on a beach."
        map[1][2] = "You are in a swamp."
        map[2][2] = "You are in a jungle."
        map[3][2] = "You are at a temple."
        map[0][3] = "You are on a snowy hill."
        map[1][3] = "You are in a volcano."
        map[2][3] = "You are in a castle."
        map[3][3] = "You found the treasure! Congratulations, you win!"
    }

    fun move(where: () -> Unit) {
        where()
        if (!isRunning) return

        println(map[location.x][location.y])

        if (location.x == 3 && location.y == 3) {
            isRunning = false
        }
    }

    fun makeMove(direction: String?) {
        val dir = direction?.lowercase()?.trim()
        when (dir) {
            "n" -> move(north)
            "s" -> move(south)
            "e" -> move(east)
            "w" -> move(west)
            else -> move(end)
        }
    }
}

fun main() {
    val game = Game()
    while (game.isRunning) {
        print("Enter a direction: n/s/e/w: ")
        val input = readLine()
        game.makeMove(input)
    }
}