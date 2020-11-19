package image

/**
 * Represents one image
 *
 * @param pixelGrid - 2D array of pixels
 */
class Image(val pixelGrid: Array[Array[Pixel]])
{
    val height: Int = pixelGrid.length
    val width: Int = pixelGrid(0).length

    require(height > 0 && width > 0, "Height and width must be > 0")

    /**
     * Accesses pixel at (row,col)-coordinates
     *
     * @param y - row
     * @param x - col
     * @return Pixel
     */
    def getPixel(y: Int, x: Int): Pixel = pixelGrid(y)(x)
}
