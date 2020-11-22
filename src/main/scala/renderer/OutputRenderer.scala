package renderer

import model.AsciiGrid

/**
 * Generic prescription for all output renderers
 */
trait OutputRenderer
{
    /**
     * Transforms ASCII grid into easily writable string
     * Default implementation: joins all chars in a row and then joins all rows with line separator
     *
     * @param asciiGrid grid of chars
     * @return stringified grid of chars
     */
    def stringify(asciiGrid: AsciiGrid): String = asciiGrid.grid.map(_.mkString + System.lineSeparator).mkString

    /**
     * Writes the final grid of ASCII chars into some type of a output object
     *
     * @param asciiGrid 2D array of chars representing ASCII-fied image
     */
    def render(asciiGrid: AsciiGrid): Unit
}
