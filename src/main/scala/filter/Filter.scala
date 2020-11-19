package filter

import image.{Image, Pixel}

/**
 * Generic prescription for all filters
 */
trait Filter
{
    /**
     * Just a syntax sugar for more readable code
     */
    type pixelGrid = Array[Array[Pixel]]

    /**
     * Applies filter to given Image
     *
     * @param img - original image
     * @return filtered image
     */
    def applyTo(img: Image): Image
}
