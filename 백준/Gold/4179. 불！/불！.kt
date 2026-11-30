lateinit var adj: Array<Array<String>>
lateinit var hop: Array<Array<Int>>
val queue = ArrayDeque<Pair<Int, Int>>()
var fireList = mutableListOf<Pair<Int, Int>>()
val movX = listOf(0, 1, 0, -1)
val movY = listOf(1, 0, -1, 0)
var r = 0
var c = 0


fun main() {

    val (row, col) = readln().split(" ").map { it.toInt() }
    r = row
    c = col
    hop = Array(r) { Array(c) { -1 } }

    adj = Array(r) { Array(c) { "" } }
    for (x in 0..<r) {
        val line = readln().trim()
        for (y in 0..<c) {
            adj[x][y] = line[y].toString()
        }
    }

    var startX = 0
    var startY = 0

    for (x in adj.indices) {
        for (y in 0..< c) {
            if (adj[x][y] == "J") {
                startX = x
                startY = y
            }

            if (adj[x][y] == "F") {
                fireList.add(Pair(x, y))
            }
        }
    }
    hop[startX][startY] = 0
    queue.add(Pair(startX, startY))
    bfs()

}

fun bfs() {

    while (queue.isNotEmpty()) {
        val size = queue.size
        repeat(size) {
            val (curX, curY) = queue.first()
            queue.removeFirst()
            if (
                adj[curX][curY] != "F" &&
                (curX == r - 1 ||
                curX == 0 ||
                curY == c - 1 ||
                curY == 0)
            ) {
                print(hop[curX][curY] + 1)
                return
            }

            for (i in 0..3) {
                val nextX = curX + movX[i]
                val nextY = curY + movY[i]
                if (
                    nextX in 0..<r &&
                    nextY in 0..<c &&
                    adj[nextX][nextY] != "#" &&
                    adj[nextX][nextY] != "F" &&
                    hop[nextX][nextY] == -1
                ) {
                    queue.add(Pair(nextX, nextY))
                    hop[nextX][nextY] = hop[curX][curY] + 1
                }
            }
        }
        firee()
    }
    print("IMPOSSIBLE")
}

fun firee() {
    val newFireList = mutableListOf<Pair<Int, Int>>()
    fireList.forEach {
        val (curX, curY) = it
        for (i in 0..3) {
            val nextX = curX + movX[i]
            val nextY = curY + movY[i]
            if (
                nextX in 0..<r &&
                nextY in 0..<c &&
                adj[nextX][nextY] != "#" &&
                adj[nextX][nextY] != "F"
            ) {
                adj[nextX][nextY] = "F"
                newFireList.add(Pair(nextX, nextY))
            }
        }
    }
    fireList = newFireList
}
