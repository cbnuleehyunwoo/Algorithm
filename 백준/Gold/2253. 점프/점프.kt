import kotlin.math.abs

lateinit var bridge: Array<Int>
lateinit var hop: Array<Array<Int>>
val queue = ArrayDeque<Pair<Int, Int>>()
const val MAX_SPEED = 150
fun main() {
    val (n, m) = readln().split(" ").map { it.toInt() }
    bridge = Array(n + 1) { 0 }
    hop = Array(n + 1) { Array(MAX_SPEED + 1){ -1 } }

    repeat(m) {
        val tinyStone = readln().toInt()
        bridge[tinyStone] = -1
    }
    
    if(bridge[2] == -1) {
        print(-1)
        return
    }
    
    queue.add(2 to 1)
    hop[2][1] = 1
    bfs(n)
}

fun bfs(target: Int) {
    while (queue.isNotEmpty()) {
        val cur = queue.removeFirst()
        val (curPos, curPow) = cur
        if (curPos == target) {
            print(hop[curPos][curPow])
            return
        }
        for (next in listOf(curPos + curPow, curPos + curPow + 1, curPos + curPow - 1)) {
            val nextPow = abs((next - curPos))
            if(nextPow !in 1..MAX_SPEED) continue
            if (
                next in 1..target &&
                hop[next][nextPow] == -1 &&
                bridge[next] != -1
            ) {
                queue.add(next to nextPow)
                hop[next][nextPow] = hop[curPos][curPow] + 1
            }
        }
    }
    print(-1)
    return
}