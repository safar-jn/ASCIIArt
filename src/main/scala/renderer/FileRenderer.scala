package renderer

import java.io.{BufferedWriter, File, FileWriter}

/**
 * Extension for writing into file
 *
 * @param path path to a file to write into
 */
class FileRenderer(val path: String) extends OutputRenderer
{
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

        bw.write(asciiGrid.map(_.mkString + System.lineSeparator).mkString)
        bw.close()
    }
}
