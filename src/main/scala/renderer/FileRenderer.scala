package renderer

import java.io.{BufferedWriter, File, FileWriter}
import model.AsciiGrid

/**
 * Extension for writing into file
 *
 * @param path path to a file to write into
 */
class FileRenderer(val path: String) extends OutputRenderer
{
    require(path.nonEmpty, "Path to an output file must be set")

    /**
     * Writes the final grid of ASCII chars into a file
     *
     * @param asciiGrid 2D array of chars representing ASCII-fied image
     */
    override def render(asciiGrid: AsciiGrid): Unit =
    {
        val file: File = new File(path)
        val fw: FileWriter = new FileWriter(file)
        val bw: BufferedWriter = new BufferedWriter(fw)

        bw.write(this.stringify(asciiGrid))
        bw.close()
    }
}
