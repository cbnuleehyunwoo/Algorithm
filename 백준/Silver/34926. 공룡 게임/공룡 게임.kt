var visited = BooleanArray(0)
var map: List<String> = listOf()
val queue = ArrayDeque<Int>()
fun main() {
    val (n, k) = readln().split(" ").map { it.toInt() }
    map = readln().split("")
    visited = BooleanArray(map.size + 1) {false}
    Bfs(1, n, k)

}

fun Bfs(v: Int, target: Int, jump: Int) {
    visited[v] = true
    queue.addLast(v)

    while(queue.isNotEmpty()) {
        val cur = queue.first()
        queue.removeFirst()
        if(cur >= target) {
            print("YES")
            return
        }

        val nextPos = intArrayOf(cur + 1, cur + jump)
        for(next in nextPos) {
            if(next in 0..target && !visited[next] && map[next] == "_") {
                visited[next] = true
                queue.addLast(next)
            }
        }
    }
    print("NO")
}
