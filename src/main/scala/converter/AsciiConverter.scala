package converter

import model.{Image, Pixel}

/**
 * Generic prescription for all AsciiConverters
 */
trait AsciiConverter
{
    /**
     * List containing chars used for the resulting ASCII image
     */
    val _set: List[Char]

    /**
     * Main logic used for transforming pixels into chars
     * Default implementation: uses the 10 levels of grey method
     *      simply takes greyscale value of given pixel and assigns it a char from _set:
     *          _set.head being darkest
     *          _set.last being brightest
     *
     * @param pixel original RGB pixel
     * @return char which represents converted pixel
     */
    def pixelTransform(pixel: Pixel): Char = pixel.greyscale match
    {
        case x if x <= 0 => _set.head
        case x if x >= 255 => _set.last
        case _ => _set(((_set.length - 1) * pixel.greyscale / 255).ceil.toInt)
    }

    /**
     * Just a syntax sugar for nicer code
     */
    type AsciiGrid = Vector[Vector[Char]]
    type MutableAsciiGrid = Array[Array[Char]]

    /**
     * Specifies how to transform Image into ASCII
     * Default implementation: applies pixelTransform() to all pixels in an image
     *
     * @param img original Image
     * @return 2D array of chars which represents converted ASCII image
     */
    def convert(img: Image): AsciiGrid =
    {
        val grid: MutableAsciiGrid = Array.ofDim[Char](img.height, img.width)

        for(y <- 0 until img.height; x <- 0 until img.width)
            grid(y)(x) = this.pixelTransform(img.getPixel(y, x))

        grid.map(_.toVector).toVector
    }
}
