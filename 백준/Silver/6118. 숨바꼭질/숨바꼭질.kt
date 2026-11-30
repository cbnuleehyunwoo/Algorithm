lateinit var adj: Array<MutableList<Int>>
lateinit var hop: Array<Int>
val queue = ArrayDeque<Int>()
fun main() {
    val (n, m) = readln().split(" ").map { it.toInt() }
    hop = Array(n + 1) { -1 }
    adj = Array(n + 1) { mutableListOf() }
    repeat(m) {
        val (start, end) = readln().split(" ").map { it.toInt() }
        adj[start].add(end)
        adj[end].add(start)
    }
    queue.add(1)
    hop[1] = 0
    bfs(n)
    val maxHopIdx = (1..n).maxByOrNull { hop[it] } ?: 1
    val maxHop = hop[maxHopIdx]
    val sameMaxHopCount = hop.count { it == maxHop }

    print(listOf(maxHopIdx, maxHop, sameMaxHopCount).joinToString(" "))
}

fun bfs(target: Int) {
    while(queue.isNotEmpty()) {
        val cur = queue.first()
        queue.removeFirst()

        for (next in adj[cur]) {
            if(hop[next] == -1 && next <= target) {
                queue.add(next)
                hop[next] = hop[cur] + 1
            }
        }
    }
    return
}