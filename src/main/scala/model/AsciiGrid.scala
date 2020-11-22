package model

/**
 * Extension for grids made of chars
 *
 * @param grid 2D vector of chars
 */
case class AsciiGrid(override val grid: Vector[Vector[Char]]) extends Grid
{
    /**
     * Returns pixel at given position
     *
     * @param y - row
     * @param x - col
     * @return pixel at (y,x) position
     */
    override def apply(y: Int, x: Int): Char = this.grid(y)(x)
}
