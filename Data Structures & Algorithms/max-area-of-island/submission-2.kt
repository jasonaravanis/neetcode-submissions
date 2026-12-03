data class Tile(val r: Int, val c: Int)

class Solution {
    val knownTileSet = HashSet<Tile>()
    val islandTileStack = ArrayDeque<Tile>()
    var maxIslandArea = 0


    fun maxAreaOfIsland(grid: Array<IntArray>): Int {
        for (r in grid.indices) {
            for (c in grid[0].indices) {
                val tile = Tile(r, c)
                if (knownTileSet.contains(tile)) continue
                if (grid[tile.r][tile.c] == 0) {
                    knownTileSet.add(tile)
                    continue
                }
                // tile is new, and is land
                islandTileStack.addLast(tile)
                val islandSize = getIslandSize(grid)
                maxIslandArea = maxOf(maxIslandArea, islandSize)
            }
        }

        return maxIslandArea
    }

    fun getIslandSize(grid: Array<IntArray>): Int {
        var islandSize = 0
        while (!islandTileStack.isEmpty()) {
            val tile = islandTileStack.removeLast()
            if (knownTileSet.contains(tile)) continue else knownTileSet.add(tile)
            islandSize++
            getNeighbouringLandTiles(tile, grid[0].size, grid.size )
                .filter { grid[it.r][it.c] == 1 }
                .filter { !knownTileSet.contains(it) }
                .forEach { islandTileStack.addLast(it) }
        }
        return islandSize
    }

    fun getNeighbouringLandTiles(tile: Tile, gridWidth: Int, gridHeight: Int): List<Tile> {
        val top = Tile(tile.r - 1, tile.c)
        val bottom = Tile(tile.r + 1, tile.c)
        val left = Tile(tile.r, tile.c - 1)
        val right = Tile(tile.r, tile.c + 1)

        val neighbouringTiles = listOf(top, bottom, left, right)
            .filter { it.r in 0 until gridHeight}
            .filter { it.c in 0 until gridWidth}

        return neighbouringTiles
    }
}
