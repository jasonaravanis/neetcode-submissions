class Solution {
    fun uniquePaths(
        m: Int,
        n: Int,
    ): Int {
        var currentRow = IntArray(n) { 0 }
        var previousRow = IntArray(n) { 1 }

        repeat(m - 1) {
            for (i in currentRow.size - 1 downTo 0) {
                val right = if (i == currentRow.size - 1) 0 else currentRow[i + 1]
                val bottom = previousRow[i]
                currentRow[i] = right + bottom
            }
            previousRow = currentRow
        }
        return previousRow[0]
    }
}
