package filter

import image.{Image, Pixel}

/**
 * Filter for raising/decreasing greyscale value
 *
 * @param brightness - level of brightness
 */
class BrightnessFilter(val brightness: Int) extends Filter
{
    /**
     * Applies filter to given Image
     *
     * @param img - original image
     * @return filtered image
     */
    override def applyTo(img: Image): Image =
    {
        val filtered: pixelGrid = Array.ofDim[Pixel](img.height, img.width)

        for(y <- 0 until img.height; x <- 0 until img.width)
            filtered(y)(x) =
            {
                val gs: Int = img.getPixel(y, x).greyscale + this.brightness
                gs match
                {
                    case x if x < 0 => new Pixel(0)
                    case x if x > 255 => new Pixel(0)
                    case _ => new Pixel(gs)
                }
            }

        new Image(filtered)
    }
}
