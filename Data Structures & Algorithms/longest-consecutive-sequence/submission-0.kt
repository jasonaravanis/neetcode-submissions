class Solution {
    fun longestConsecutive(nums: IntArray): Int {
        val hashmap = mutableMapOf<Int, Int>()
        for ((i, num) in nums.withIndex()) {
            hashmap[num] = i
        }
        var maxLength = 0
        val consumed = mutableSetOf<Int>()
        for (num in nums) {
            if (consumed.contains(num)) continue
            var next = num + 1
            var previous = num - 1
            var length = 1
            while (true) {
                val nextIntIndex = hashmap[next]
                val prevIntIndex = hashmap[previous]
                if (nextIntIndex != null) {
                    consumed.add(nextIntIndex)
                    length++
                    next += 1
                    
                } else if (prevIntIndex != null) {
                    consumed.add(prevIntIndex)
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
