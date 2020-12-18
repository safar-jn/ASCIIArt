package filter

import model.{Image, Pixel, PixelGrid}

/**
 * Filter for flipping the Image
 *
 * @param axis axis to flip by {x,y}
 */
class FlipFilter(val axis: Char) extends Filter
{
    require(axis.toLower == 'x' || axis.toLower == 'y', "Axis must be 'x' or 'y'")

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
            filtered(y)(x) = this.axis match
            {
                case 'x' => img.getPixel(img.height - y - 1, x)
                case 'y' => img.getPixel(y, img.width - x - 1)
            }

        Image(PixelGrid(filtered.map(_.toVector).toVector))
    }
}
