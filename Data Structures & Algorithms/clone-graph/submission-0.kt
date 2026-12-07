/*
Definition for a Node.
class Node(var `val`: Int) {
    var neighbors: ArrayList<Node?> = ArrayList()
}
*/

class Solution {
    fun cloneGraph(node: Node?): Node? {
        val visited = HashMap<Int, Node>()
        if (node == null) return null
        val newNode = cloneNode(node, visited)
        return newNode
    }

    private fun cloneNode(originalNode: Node, visited: HashMap<Int, Node>): Node {
        val nodeIndex = originalNode.`val`
        val newNode = Node(nodeIndex)
        visited[nodeIndex] = newNode
        val nonNullNeighbours = originalNode.neighbors.filterNotNull()
        for (neighbor in nonNullNeighbours) {
            val index = neighbor.`val`
            var node: Node? = null
            if (visited.containsKey(index)) {
                node = visited[index]
            } else {
                val newNeighbourNode = cloneNode(neighbor, visited)
                node = newNeighbourNode
            }
            newNode.neighbors.add(node)
        }
        return newNode
    }
}
