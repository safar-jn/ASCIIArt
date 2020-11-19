package image

/**
 * Inner representation of colored image
 *
 * @param pixelGrid - 2D array of pixels
 */
class Image(val pixelGrid: Array[Array[Pixel]])
{
    val width: Int = pixelGrid(0).length
    val height: Int = pixelGrid.length

    require(width != 0 && height != 0, "Width and Height must be > 0")

    /**
     * Accesses pixel at (x,y)-coordinates
     *
     * @param x - col
     * @param y - row
     * @return Pixel
     */
    def getPixel(x: Int, y: Int): Pixel = pixelGrid(y)(x)
}
