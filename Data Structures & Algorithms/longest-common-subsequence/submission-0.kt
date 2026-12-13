class Solution {
    fun longestCommonSubsequence(
        text1: String,
        text2: String,
    ): Int {
        val grid = Array(text1.length + 1) { IntArray(text2.length + 1) { 0 } }
        for (i in text1.lastIndex downTo 0) {
            for (j in text2.lastIndex downTo 0) {
                if (text1[i] == text2[j]) {
                    grid[i][j] = 1 + grid[i + 1][j + 1]
                } else {
                    grid[i][j] = maxOf(grid[i][j + 1], grid[i + 1][j])
                }
            }
        }

        return grid[0][0]
    }
}
