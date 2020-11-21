package model

/**
 * Represents one pixel
 * r,g,b are filled only for colored pixels
 *  (note: only uses RGB, because other color models, like CMYK, can be converted into RGB)
 */
class Pixel private(val greyscale: Int, val r: Option[Int], val g: Option[Int], val b: Option[Int])
{
    require(greyscale >= 0 && greyscale <= 255, "Greyscale must be in range <0;255>")

    if(r.isDefined || g.isDefined || b.isDefined)
    {
        require(r.get >= 0 && r.get <= 255, "RGB (red) values must be in range <0;255>")
        require(g.get >= 0 && g.get <= 255, "RGB (green) values must be in range <0;255>")
        require(b.get >= 0 && b.get <= 255, "RGB (blue) values must be in range <0;255>")
    }

    /**
     * Auxiliary constructor for creating pixels using greyscale (RGB remains empty)
     *
     * @param greyscale greyscale value of a pixel
     */
    def this(greyscale: Int) = this(greyscale, None, None, None)

    /**
     * Auxiliary constructor for creating pixels using RGB
     * Greyscale value is calculated by formula: ((0.3 * Red) + (0.59 * Green) + (0.11 * Blue))
     *
     * @param r red
     * @param g green
     * @param b blue
     */
    def this(r: Int, g: Int, b: Int) =
        this(((0.3 * r) + (0.59 * g) + (0.11 * b)).round.toInt, Some(r), Some(g), Some(b))

    /**
     * Helper for comparing two pixels
     *  true if both are only greyscale and their greyscale values equal
     *  or if both are rgb and all their values are equal
     *
     * @param pixel object
     * @return true if two pixel have same values
     */
    override def equals(pixel: Any): Boolean = pixel match
    {
        case p: Pixel =>
        {
            if(p.r.isEmpty && this.r.isEmpty)
                p.greyscale == this.greyscale
            else if(p.r.isDefined && this.r.isDefined)
                p.r.get == this.r.get && p.g.get == this.g.get && p.b.get == this.b.get && p.greyscale == this.greyscale
            else
                false
        }
        case _ => false
    }
}
