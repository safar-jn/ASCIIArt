package filter

import model.{Image, Pixel, PixelGrid}

/**
 * Filter for raising/decreasing brightness (greyscale value) of given Image
 *
 * @param brightness level of brightness to add/subtract
 */
class BrightnessFilter(val brightness: Int) extends Filter
{
    /**
     * Applies Filter to given Image
     *
     * @param img original Image
     * @return filtered Image
     */
    override def applyTo(img: Image): Image =
    {
        val filtered: MutablePixelGrid = Array.ofDim[Pixel](img.height, img.width)

        for(y <- 0 until img.height; x <- 0 until img.width)
            filtered(y)(x) =
            {
                val gs: Int = img.getPixel(y, x).greyscale + this.brightness
                gs match
                {
                    case x if x < 0 => Pixel(0)
                    case x if x > 255 => Pixel(255)
                    case _ => Pixel(gs)
                }
            }

        Image(PixelGrid(filtered.map(_.toVector).toVector))
    }
}
