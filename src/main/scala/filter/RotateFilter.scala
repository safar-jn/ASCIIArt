package filter

import image.{Image, Pixel}

/**
 * Filter for rotating the image
 *
 * @param degrees - number of degrees to rotate
 */
class RotateFilter(val degrees: Int) extends Filter
{
    require(degrees % 90 == 0, "Number of degrees must be divisible by 90")

    /**
     * Applies filter to given Image
     *
     * @param img - original image
     * @return filtered image
     */
    override def applyTo(img: Image): Image = throw new Exception("Missing implementation: RotateFilter")
}
