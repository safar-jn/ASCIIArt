package renderer

import java.io.File
import java.nio.file.{Files, Paths}

import model.AsciiGrid
import org.scalatest.FunSuite

class FileRendererTest extends FunSuite
{
    val ascii: AsciiGrid = AsciiGrid(
        Vector(
            Vector('a', 'b'),
            Vector('c', 'd')
        )
    )
    val res: String = s"ab${System.lineSeparator}cd${System.lineSeparator}"

    test("__file_renderer_stringify__")
    {
        assert(new FileRenderer("/path").stringify(ascii) == res)
    }

    test("__file_renderer_render__")
    {
        val tempFile: File = File.createTempFile("renderer", ".txt")
        new FileRenderer(tempFile.getCanonicalPath).render(ascii)

        assert(Files.readAllBytes(Paths.get(tempFile.getCanonicalPath)).map(_.toChar).mkString == res)
    }

    test("__file_renderer_invalid__")
    {
        assertThrows[IllegalArgumentException](new FileRenderer(""))
    }
}
