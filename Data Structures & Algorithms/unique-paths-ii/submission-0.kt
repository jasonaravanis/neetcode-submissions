class Solution {
    fun uniquePathsWithObstacles(obstacleGrid: Array<IntArray>): Int {
        val gridWidth = obstacleGrid[0].size
        val gridHeight = obstacleGrid.size
        if (obstacleGrid[gridHeight - 1][gridWidth - 1] == 1) return 0
        var previousRow = IntArray(gridWidth) { 0 }
        var currentRow = IntArray(gridWidth) { 0 }
        currentRow[gridWidth - 1] = 1

        for (r in gridHeight - 1 downTo 0) {
            for (c in gridWidth - 1 downTo 0) {
                if (r == gridHeight - 1 && c == gridWidth - 1) continue

                currentRow[c] =
                    when {
                        obstacleGrid[r][c] == 1 -> 0
                        c == gridWidth - 1 -> previousRow[c]
                        else -> currentRow[c + 1] + previousRow[c]
                    }
            }
            previousRow = currentRow
        }

        return previousRow[0]
    }
}
