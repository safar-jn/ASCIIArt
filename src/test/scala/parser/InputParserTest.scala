package parser

import asciifier.SimpleAsciifier
import loader.ImageLoader
import org.mockito.MockitoSugar.mock
import org.scalatest.FunSuite
import renderer.OutputRenderer

/**
 * Testing InputParser trait defaults
 */
class InputParserTest extends FunSuite
{
    object MockParser extends InputParser
    {
      override def loader: ImageLoader = mock[ImageLoader]
      override def renderers: List[OutputRenderer] = List.empty
    }

    test("__input_parser_defaults__")
    {
        assert(MockParser.converter.isInstanceOf[SimpleAsciifier])
        assert(MockParser.filters.isEmpty)
    }
}
