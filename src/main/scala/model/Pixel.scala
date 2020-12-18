package model

/**
 * Represents one pixel
 * r,g,b are filled only for colored pixels
 *  (note: only uses RGB, because other color models, like CMYK, can be converted into RGB)
 */
case class Pixel(r: Option[Int], g: Option[Int], b: Option[Int], greyscale: Int)
{
    require(greyscale >= 0 && greyscale <= 255, "Greyscale must be in range <0;255>")

    /**
     * If one of the RGB values is set, then require all of them and check if greyscale is correct
     */
    if(r.isDefined || g.isDefined || b.isDefined)
    {
        require(r.isDefined && r.get >= 0 && r.get <= 255, "RGB (red) values must be in range <0;255>")
        require(g.isDefined && g.get >= 0 && g.get <= 255, "RGB (green) values must be in range <0;255>")
        require(b.isDefined && b.get >= 0 && b.get <= 255, "RGB (blue) values must be in range <0;255>")
        require(
            greyscale == ((0.3 * r.get) + (0.59 * g.get) + (0.11 * b.get)).round.toInt,
            "Greyscale value doesn't correspond with RGB values"
        )
    }

    /**
     * Auxiliary constructor for creating pixels using greyscale (RGB remains empty)
     *
     * @param greyscale greyscale value of a pixel
     */
    def this(greyscale: Int) = this(None, None, None, greyscale)

    /**
     * Auxiliary constructor for creating pixels using RGB
     * Greyscale value is calculated by formula: ((0.3 * Red) + (0.59 * Green) + (0.11 * Blue))
     *
     * @param r red
     * @param g green
     * @param b blue
     */
    def this(r: Int, g: Int, b: Int) =
        this(Some(r), Some(g), Some(b), ((0.3 * r) + (0.59 * g) + (0.11 * b)).round.toInt)
}

object Pixel
{
    /**
     * Overloaded apply for creating only greyscale pixels
     *
     * @param greyscale greyscale value of a pixel
     * @return new greyscale pixel
     */
    def apply(greyscale: Int): Pixel = new Pixel(greyscale)

    /**
     * Overloaded apply for creating RGB pixels
     *
     * @param r red
     * @param g green
     * @param b blue
     * @return new RGB pixel
     */
    def apply(r: Int, g: Int, b: Int): Pixel = new Pixel(r, g, b)
}
