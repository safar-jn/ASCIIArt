package filter

import model.{Image, Pixel}

/**
 * Generic prescription for all filters
 */
trait Filter
{
    /**
     * Just a syntax sugar for nicer code
     */
    type MutablePixelGrid = Array[Array[Pixel]]

    /**
     * Applies filter to given image
     *
     * @param img original image
     * @return filtered image
     */
    def applyTo(img: Image): Image
}
