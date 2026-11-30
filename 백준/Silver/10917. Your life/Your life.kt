lateinit var adj: Array<MutableList<Int>>
var hop = IntArray(0)
val queue = ArrayDeque<Int>()

fun main() {
    val (size, cnt) = readln().split(" ").map { it.toInt() }

    adj = Array(size + 1) {mutableListOf<Int>()}
    hop = IntArray(size + 1) { -1 }
    repeat(cnt) {
        val (start, end) = readln().split(" ").map { it.toInt() }
        adj[start].add(end)
    }
    Bfs(1, size)
}

fun Bfs(v: Int, target: Int) {
    hop[v] = 0
    queue.addLast(v)

    while (queue.isNotEmpty()) {
        val cur = queue.first()
        queue.removeFirst()
        if (cur == target) {
            print(hop[cur])
            return
        }

        for (next in adj[cur]) {
            if (hop[next] == -1) {
                hop[next] = hop[cur] + 1
                queue.addLast(next)
            }
        }
    }
    print(-1)
}
