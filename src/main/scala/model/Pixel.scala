package model

/**
 * Represents one pixel
 * r,g,b are filled only for colored pixels
 *  (note: only uses RGB, because other color models, like CMYK, can be converted into RGB)
 */
class Pixel(val greyscale: Int, val r: Option[Int]=None, val g: Option[Int]=None, val b: Option[Int]=None)
{
    require(greyscale >= 0 && greyscale <= 255, "Greyscale must be in range <0;255>")

    /**
     * Auxiliary constructor for creating pixels using RGB
     * Greyscale value is calculated by formula: ((0.3 * Red) + (0.59 * Green) + (0.11 * Blue))
     *
     * @param r red
     * @param g green
     * @param b blue
     */
    def this(r: Int, g: Int, b: Int) = this(((0.3 * r) + (0.59 * g) + (0.11 * b)).toInt, Some(r), Some(g), Some(b))
}
