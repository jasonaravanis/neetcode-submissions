class Solution {
    fun longestConsecutive(nums: IntArray): Int {
        val hashmap = mutableMapOf<Int, Int>()
        for ((i, num) in nums.withIndex()) {
            hashmap[num] = i
        }
        var maxLength = 0
        val consumedIndexes = mutableSetOf<Int>()
        for ((i, num) in nums.withIndex()) {
            if (consumedIndexes.contains(i)) continue
            var next = num + 1
            var previous = num - 1
            var length = 1
            while (true) {
                val nextIntIndex = hashmap[next]
                val prevIntIndex = hashmap[previous]
                if (nextIntIndex != null) {
                    consumedIndexes.add(nextIntIndex)
                    length++
                    next += 1
                } else if (prevIntIndex != null) {
                    consumedIndexes.add(prevIntIndex)
                    length++
                    previous -= 1
                } else {
                    break
                }
            }
            maxLength = maxOf(length, maxLength)
        }
        return maxLength
    }
}
