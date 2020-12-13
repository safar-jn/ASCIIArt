package model

/**
 * Represents one image
 *
 * @param pixelGrid 2D grid of pixels
 */
case class Image(private val pixelGrid: PixelGrid)
{
    /**
     * Helper variables for height and width of the image
     */
    val height: Int = pixelGrid.height
    val width: Int = pixelGrid.width

    /**
     * Accesses pixel at (y,x) position
     *
     * @param y row
     * @param x col
     * @return pixel at (y,x) position
     */
    def getPixel(y: Int, x: Int): Pixel = this.pixelGrid(y,x)
}
