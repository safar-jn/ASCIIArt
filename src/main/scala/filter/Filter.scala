package filter

import model.{Image, Pixel}

/**
 * Generic prescription for all Filters
 */
trait Filter
{
    /**
     * Just a syntax sugar for nicer code
     */
    type MutablePixelGrid = Array[Array[Pixel]]

    /**
     * Applies Filter to given Image
     *
     * @param img original Image
     * @return filtered Image
     */
    def applyTo(img: Image): Image
}
