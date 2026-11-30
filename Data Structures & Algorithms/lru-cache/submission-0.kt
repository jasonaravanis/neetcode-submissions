class ListNode(
    val key: Int,
    var value: Int,
) {
    var next: ListNode? = null
    var previous: ListNode? = null
}

class LRUCache(
    capacity: Int,
) {
    val capacity = capacity
    private val map = mutableMapOf<Int, ListNode>()

    private var head: ListNode? = null
    private var tail: ListNode? = null

    private fun unlinkNode(node: ListNode) {
        if (node == head) head = node.next
        if (node == tail) tail = node.previous

        node.previous?.next = node.next
        node.next?.previous = node.previous

        node.next = null
        node.previous = null
    }

    private fun insertAtHead(node: ListNode) {
        if (head == tail && head == null) {
            head = node
            tail = node
        } else {
            node.next = head
            head?.previous = node
            head = node
        }
    }

    fun get(key: Int): Int {
        val node = map[key] ?: return -1
        unlinkNode(node)
        insertAtHead(node)

        return node.value
    }

    fun put(
        key: Int,
        value: Int,
    ) {
        val node = map[key]
        if (node != null) {
            node.value = value
            unlinkNode(node)
            insertAtHead(node)
        } else {
            val newNode = ListNode(key, value)
            map[key] = newNode
            insertAtHead(newNode)

            if (map.size > capacity) {
                map.remove(tail?.key)
                tail = tail?.previous
                tail?.next = null
            }
        }
    }
}
