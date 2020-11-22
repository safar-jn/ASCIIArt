package filter

import model.{Image, Pixel, PixelGrid}

/**
 * Filter for inverting the image (255 - greyscale)
 */
class InvertFilter extends Filter
{
    /**
     * Applies filter to given Image
     *
     * @param img original image
     * @return filtered image
     */
    override def applyTo(img: Image): Image =
    {
        val filtered: MutablePixelGrid = Array.ofDim[Pixel](img.height, img.width)

        for(y <- 0 until img.height; x <- 0 until img.width)
            filtered(y)(x) = Pixel(255 - img.getPixel(y, x).greyscale)

        Image(PixelGrid(filtered.map(_.toVector).toVector))
    }
}
