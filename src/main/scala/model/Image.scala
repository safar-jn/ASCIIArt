package model

/**
 * Represents one image
 *
 * @param pixelGrid 2D grid of pixels
 */
class Image(val pixelGrid: Vector[Vector[Pixel]])
{
    require(pixelGrid.nonEmpty && pixelGrid(0).nonEmpty, "Height and width must be > 0")

    /**
     * Helper variables for height and width of the image
     */
    val height: Int = pixelGrid.length
    val width: Int = pixelGrid(0).length

    /**
     * Accesses pixel at (row,col)-coordinates
     *
     * @param y row
     * @param x col
     * @return Pixel
     */
    def getPixel(y: Int, x: Int): Pixel = pixelGrid(y)(x)

    /**
     * Helper for comparing two images
     *  true if sizes and all pixels of both images are equal
     *
     * @param img object
     * @return true if two images have same pixels
     */
    override def equals(img: Any): Boolean = img match
    {
        case i: Image =>
        {
            if(i.height != this.height || i.width != this.width)
                return false

            for(y <- 0 until this.height; x <- 0 until this.width)
                if(i.pixelGrid(y)(x) != this.pixelGrid(y)(x))
                    return false
            true
        }
        case _ => false
    }
}
