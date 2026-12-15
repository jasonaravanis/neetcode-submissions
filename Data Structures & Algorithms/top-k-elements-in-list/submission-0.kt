class Solution {
    fun topKFrequent(
        nums: IntArray,
        k: Int,
    ): IntArray {
        val minHeap = PriorityQueue<Pair<Int, Int>>(compareBy {it.first})
        val counts =
            nums
                .asList()
                .groupingBy { it }
                .eachCount()

        for (entry in counts.entries) {
            minHeap.add(Pair(entry.value, entry.key))
            if (minHeap.size > k) {
                minHeap.poll()
            }
        }

        return minHeap.map { it.second }.toIntArray()
    }
}
