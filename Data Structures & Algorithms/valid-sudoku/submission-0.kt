class Solution {
    fun isValidSudoku(board: Array<CharArray>): Boolean {
        for (r in board.indices) {
            if (!isValidRow(r, board)) return false
        }
        for (c in board[0].indices) {
            if (!isValidColumn(c, board)) return false
        }

        for (i in board.indices step 3) {
            for (j in board[0].indices step 3) {
                if (!isValidSubgrid(i, j, board)) return false
            }
        }

        return true
    }

    private fun isValidRow(
        rowIndex: Int,
        board: Array<CharArray>,
    ): Boolean {
        val charSet = mutableSetOf<Char>()
        for (i in board.indices) {
            val char = board[rowIndex][i]
            if (char == '.') continue
            if (charSet.contains(char)) return false
            charSet.add(char)
        }
        return true
    }

    private fun isValidColumn(
        colIndex: Int,
        board: Array<CharArray>,
    ): Boolean {
        val charSet = mutableSetOf<Char>()
        for (i in board[0].indices) {
            val char = board[i][colIndex]
            if (char == '.') continue
            if (charSet.contains(char)) return false
            charSet.add(char)
        }
        return true
    }

    private fun isValidSubgrid(
        rowStart: Int,
        colStart: Int,
        board: Array<CharArray>,
    ): Boolean {
        val charSet = mutableSetOf<Char>()
        for (i in 0 until 3) {
            for (j in 0 until 3) {
                val char = board[rowStart + i][colStart + j]
                if (char == '.') continue
                if (charSet.contains(char)) return false
                charSet.add(char)
            }
        }
        return true
    }
}
