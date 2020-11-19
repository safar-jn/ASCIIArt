package filter

import image.Image

/**
 * Filter for scaling the image
 *
 * @param scale - amount to scale to -> for example 0.25 = one quarter of original image
 */
class ScaleFilter(val scale: Double) extends Filter
{
    require(scale == 0.25 || scale == 1 || scale == 4, "Scale must be {0.25, 1, 4}")

    /**
     * Applies filter to given Image
     *
     * @param img - original image
     * @return filtered image
     */
    override def applyTo(img: Image): Image = throw new Exception("Missing implementation: ScaleFilter")
}
