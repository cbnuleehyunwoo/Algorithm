const val SIZE = 1002
val adj: Array<Array<String>> = Array(SIZE) { Array(SIZE) { "." } }
val hop: Array<Array<Int>> = Array(SIZE) { Array(SIZE) { -1 } }
val queue: ArrayDeque<Pair<Int, Int>> = ArrayDeque()

val movX = listOf(0, 1, 0, -1)
val movY = listOf(1, 0, -1, 0)

fun main() {
    val (x, y, n) = readln().split(" ").map { it.toInt() }
    adj[x + 500][y + 500] = "B"
    repeat(n) {
        val (s, e) = readln().split(" ").map { it.toInt() }
        adj[s + 500][e + 500] = "M"
    }
    queue.add(500 to 500)
    hop[500][500] = 0
    bfs(x + 500, y + 500)
    print(hop[x + 500][y + 500])
}

fun bfs(targetX: Int, targetY: Int) {
    while (queue.isNotEmpty()) {
        val (curX, curY) = queue.first()
        queue.removeFirst()

        if(curX == targetX && curY == targetY) {
            return
        }
        for(i in 0..3) {
            val nextX = curX + movX[i]
            val nextY = curY + movY[i]
            if(
                nextX in 0..< 1000 &&
                nextY in 0..< 1000 &&
                adj[nextX][nextY] != "M" &&
                hop[nextX][nextY] == -1
            ) {
                queue.add(nextX to nextY)
                hop[nextX][nextY] = hop[curX][curY] + 1
            }
        }
    }
}