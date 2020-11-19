package image

/**
 * Represents one RGB pixel
 *
 * @param r - red
 * @param g - green
 * @param b - blue
 */
class Pixel(val r: Int, val g: Int, val b: Int)
{
    /**
     * Greyscale value calculated by formula: ((0.3 * Red) + (0.59 * Green) + (0.11 * Blue))
     */
    def greyscale: Int = ((0.3 * r) + (0.59 * g) + (0.11 * b)).toInt
}
