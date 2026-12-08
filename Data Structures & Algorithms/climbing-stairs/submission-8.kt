class Solution {
    fun climbStairs(n: Int): Int {
        if (n <= 1) return n

        val dp = arrayOf(0, 1)

        repeat(n) {
            val tmp = dp[1]
            dp[1] = dp[0] + dp[1]
            dp[0] = tmp
        }

        return dp[1]
    }
}
