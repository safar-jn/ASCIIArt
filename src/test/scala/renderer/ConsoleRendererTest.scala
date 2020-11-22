package renderer

import java.io.ByteArrayOutputStream
import model.AsciiGrid
import org.scalatest.FunSuite

class ConsoleRendererTest extends FunSuite
{
    val ascii: AsciiGrid = AsciiGrid(
        Vector(
            Vector('a', 'b'),
            Vector('c', 'd')
        )
    )
    val res: String = s"ab${System.lineSeparator}cd${System.lineSeparator}"

    test("__console_renderer_stringify__")
    {
        assert(new ConsoleRenderer().stringify(ascii) == res)
    }

    test("__console_renderer_render__")
    {
        val output: ByteArrayOutputStream = new ByteArrayOutputStream

        Console.withOut(output){ new ConsoleRenderer().render(ascii) }
        assert(output.toString == res)
    }
}
