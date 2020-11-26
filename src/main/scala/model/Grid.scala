package model

/**
 * Generic prescription for all grids (aka. 2D vectors)
 */
trait Grid
{
    val grid: Vector[Vector[Any]]

    require(grid.nonEmpty && grid(0).nonEmpty, "Grid height and width must be > 0")

    /**
     * Helper variables for height and width of the grid
     */
    val height: Int = grid.length
    val width: Int = grid(0).length

    /**
     * Require all rows to be of same size
     */
    for(row <- grid)
        require(row.length == width, "All rows must be of same width")

    /**
     * Returns pixel at given position
     *
     * @param y - row
     * @param x - col
     * @return pixel at (y,x) position
     */
    def apply(y: Int, x: Int): Any = this.grid(y)(x)
}
