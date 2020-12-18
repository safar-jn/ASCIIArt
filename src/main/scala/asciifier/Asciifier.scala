package asciifier

import model.{Pixel, Image, AsciiGrid}

/**
 * Generic prescription for all ASCII converters (Asciifiers)
 */
trait Asciifier
{
    /**
     * List containing chars used for the resulting ASCII image
     */
    protected val charset: List[Char]

    /**
     * Main logic used for transforming pixels into chars
     * Default implementation: uses the 10 levels of grey method
     *      simply takes greyscale value of given pixel and assigns it a char from charset:
     *          charset.head being darkest
     *          charset.last being brightest
     *
     * @param pixel original RGB pixel
     * @return char which represents converted pixel
     */
    def pixelTransform(pixel: Pixel): Char = pixel.greyscale match
    {
        case x if x <= 0 => this.charset.head
        case x if x >= 255 => this.charset.last
        case _ => this.charset((this.charset.length * pixel.greyscale / 255).ceil.toInt)
    }

    /**
     * Just a syntax sugar for nicer code
     */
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

        AsciiGrid(grid.map(_.toVector).toVector)
    }
}
