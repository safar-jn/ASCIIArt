package model

/**
 * Extension for grids made of pixels
 *
 * @param grid 2D vector of pixels
 */
case class PixelGrid(grid: Vector[Vector[Pixel]]) extends Grid
{
    /**
     * Returns pixel at given position
     *
     * @param y - row
     * @param x - col
     * @return pixel at (y,x) position
     */
    override def apply(y: Int, x: Int): Pixel = this.grid(y)(x)
}
