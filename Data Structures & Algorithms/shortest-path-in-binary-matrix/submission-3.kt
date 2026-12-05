
class Solution {
    private data class Tile(
        val r: Int,
        val c: Int,
    )

    fun shortestPathBinaryMatrix(grid: Array<IntArray>): Int {
        val knownTiles = HashSet<Tile>()
        val layerTilesQueue = ArrayDeque<Tile>()
        var layerCount = 0
        if (grid[0][0] == 1) return -1
        val origin = Tile(0, 0)

        layerTilesQueue.addFirst(origin)
        while (!layerTilesQueue.isEmpty()) {
            var layerTileCount = layerTilesQueue.size
            while (layerTileCount > 0) {
                layerTileCount--
                val tile = layerTilesQueue.removeFirst()
                if (knownTiles.contains(tile)) continue else knownTiles.add(tile)
                if (tile.r == grid.size - 1 && tile.c == grid.size - 1) return layerCount + 1
                getSurroundingTiles(tile, grid.size)
                    .filter { grid[it.r][it.c] != 1 }
                    .filter { !knownTiles.contains(it) }
                    .forEach { layerTilesQueue.addLast(it) }
            }
            layerCount++
        }

        return -1
    }

    private fun getSurroundingTiles(
        tile: Tile,
        gridSize: Int,
    ): List<Tile> {
        val (r, c) = tile

        val top = Tile(r - 1, c)
        val bottom = Tile(r + 1, c)
        val left = Tile(r, c - 1)
        val right = Tile(r, c + 1)
        val topLeft = Tile(r - 1, c - 1)
        val topRight = Tile(r - 1, c + 1)
        val bottomLeft = Tile(r + 1, c - 1)
        val bottomRight = Tile(r + 1, c + 1)

        val tiles =
            listOf(top, bottom, left, right, topLeft, topRight, bottomLeft, bottomRight)
                .filter { it.r in 0 until gridSize }
                .filter { it.c in 0 until gridSize }

        return tiles
    }
}
