class Solution {
    fun rob(nums: IntArray): Int {
        val bests = intArrayOf(0, 0) // i - 1 and i - 2

        for (i in nums.indices) {
            val currentBest = maxOf(nums[i] + bests[1], bests[0])
            bests[1] = bests[0]
            bests[0] = currentBest
        }

        return bests[0]
    }
}