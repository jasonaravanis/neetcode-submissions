class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        val zeroIndexes =
            nums
                .withIndex()
                .filter { it.value == 0 }
                .map { it.index }
        if (nums.size == 1 && nums[0] == 0) {
            return intArrayOf(0)
        }
        return when (zeroIndexes.size) {
            0 -> {
                val totalSum = nums.reduce { acc, i -> acc * i }
                nums.map { totalSum / it }.toIntArray()
            }

            1 -> {
                val result = IntArray(nums.size) { 0 }
                val totalSumExcluding0 =
                    nums.foldIndexed(1) { i, acc, value ->
                        if (i == zeroIndexes[0]) acc else acc * value
                    }
                result[zeroIndexes[0]] = totalSumExcluding0
                result
            }

            else -> {
                IntArray(nums.size) { 0 }
            }
        }
    }
}