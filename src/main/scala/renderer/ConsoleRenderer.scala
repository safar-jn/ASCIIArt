package renderer

import model.AsciiGrid

/**
 * Extension for writing into console
 */
class ConsoleRenderer extends OutputRenderer
{
    /**
     * Writes the final grid of ASCII chars into console
     *
     * @param asciiGrid 2D array of chars representing ASCII-fied image
     */
    override def render(asciiGrid: AsciiGrid): Unit =
    {
        print(this.stringify(asciiGrid))
    }
}
