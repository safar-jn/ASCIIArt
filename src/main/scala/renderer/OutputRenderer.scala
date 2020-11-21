package renderer

/**
 * Generic prescription for all output renderers
 */
trait OutputRenderer
{
    /**
     * Just a syntax sugar for nicer code
     */
    type AsciiGrid = Vector[Vector[Char]]

    /**
     * Writes the final grid of ASCII chars into some type of a output object
     *
     * @param asciiGrid 2D array of chars representing ASCII-fied image
     */
    def render(asciiGrid: AsciiGrid): Unit
}
