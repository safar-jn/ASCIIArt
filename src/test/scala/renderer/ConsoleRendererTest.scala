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
    val renderer: ConsoleRenderer = new ConsoleRenderer

    test("__ConsoleRenderer_stringify__")
    {
        assert(renderer.stringify(ascii) == res)
    }

    test("__ConsoleRenderer_render__")
    {
        val output: ByteArrayOutputStream = new ByteArrayOutputStream
        Console.withOut(output){ renderer.render(ascii) }

        assert(output.toString == res)
    }
}
