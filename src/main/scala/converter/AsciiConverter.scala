package converter

import image.{Image, Pixel}

/**
 * Generic prescription for all AsciiConverters
 */
trait AsciiConverter
{
    val _set: List[Char]

    /**
     * Main logic used for transforming pixels into chars
     * Default implementation: uses the 10 levels of grey method
     *      simply takes greyscale value of given pixel and assigns it a char from _set:
     *          _set.head being darkest
     *          _set.last being brightest
     *
     * @param pixel - original RGB pixel
     * @return char which represents converted pixel
     */
    def pixelTransform(pixel: Pixel): Char = pixel.greyscale match
    {
        case x if x <= 0 => _set.head
        case x if x >= 255 => _set.last
        case _ => _set(((_set.length - 1) * pixel.greyscale / 255).ceil.toInt)
    }

    /**
     * Specifies how to transform Image into Ascii(String)
     * Default implementation: applies pixelTransform() to all pixels in an image
     *
     * @param img - original Image
     * @return string which represents converted image
     */
    def convert(img: Image): String =
    {
        var result: String = ""

        for(row <- img.pixelGrid)
        {
            for(pixel <- row)
                result += this.pixelTransform(pixel)

            result += System.lineSeparator()
        }

        result
    }
}
