package filter

import model.{Image, Pixel, PixelGrid}

/**
 * Filter for rotating the image
 *
 * @param degrees number of degrees to rotate
 */
class RotateFilter(val degrees: Int) extends Filter
{
    require(degrees % 90 == 0, "Sorry, that's too complex :( -> (number of degrees must be divisible by 90)")

    /**
     * Applies filter to given Image
     *
     * @param img original image
     * @return filtered image
     */
    override def applyTo(img: Image): Image =
    {
        // 0 -> return | 1 -> 90deg right | 2 -> 180deg | 3 -> 90deg left
        val direction: Int = this.degrees / 90 match
        {
            case x if x % 4 == 0 => return img
            case x if x < 0 => 4 + (x % 4)
            case x if x > 0 => x % 4
        }

        var filtered: MutablePixelGrid = Array.ofDim[Pixel](img.height, img.width)
        var height: Int = img.height
        var width: Int = img.width

        if(direction != 2)
        {
            filtered = Array.ofDim[Pixel](img.width, img.height)
            height = img.width
            width = img.height
        }

        for(y <- 0 until height; x <- 0 until width)
            filtered(y)(x) = direction match
            {
                case 1 => img.getPixel(width - x - 1, y)
                case 2 => img.getPixel(height - y - 1, width - x - 1)
                case 3 => img.getPixel(x, height - y - 1)
            }

        Image(PixelGrid(filtered.map(_.toVector).toVector))
    }
}
