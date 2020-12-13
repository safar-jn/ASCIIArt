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

    test("__InputParser_defaults__")
    {
        assert(MockParser.converter.isInstanceOf[SimpleAsciifier])
        assert(MockParser.filters.isEmpty)
    }

    test("__InputParser_UnknownArgumentException__")
    {
        // workaround for code coverage, otherwise missing whole class
        assert((new UnknownArgumentException).getMessage == "")
    }

    test("__InputParser_InvalidArgumentValueException__")
    {
        // workaround for code coverage, otherwise missing whole class
        assert((new InvalidArgumentValueException).getMessage == "")
    }

    test("__InputParser_MissingMandatoryArgumentException__")
    {
        // workaround for code coverage, otherwise missing whole class
        assert((new MissingMandatoryArgumentException).getMessage == "")
    }
}
