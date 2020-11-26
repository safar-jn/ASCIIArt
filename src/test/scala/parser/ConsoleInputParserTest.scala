package parser

import asciifier.SimpleAsciifier
import filter._
import loader.file._
import org.scalatest.FunSuite
import renderer._

class ConsoleInputParserTest extends FunSuite
{
    test("__console_input_parser_validate__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        assert(!parser.validate(None, "[ab]*"))
        assert(!parser.validate(Some("abc"), "[ab]*"))
        assert(parser.validate(Some("abababba"), "[ab]*"))
    }

    test("__console_input_parser_parseArg_image_valid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser

        parser.parseArg("--image", Some("file.jpg"))
        assert(parser.loader.isInstanceOf[JpgFileLoader])

        parser.parseArg("--image", Some("file.jpeg"))
        assert(parser.loader.isInstanceOf[JpgFileLoader])

        parser.parseArg("--image", Some("file.png"))
        assert(parser.loader.isInstanceOf[PngFileLoader])

        parser.parseArg("--image", Some("file.gif"))
        assert(parser.loader.isInstanceOf[GifFileLoader])

        parser.parseArg("--image", Some("../file.gif"))
        assert(parser.loader.isInstanceOf[GifFileLoader])

        parser.parseArg("--image", Some("C:\\file.gif"))
        assert(parser.loader.isInstanceOf[GifFileLoader])

        parser.parseArg("--image", Some("/root/file.gif"))
        assert(parser.loader.isInstanceOf[GifFileLoader])
    }

    test("__console_input_parser_parseArg_image_invalid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        assertThrows[InvalidArgumentValueException](parser.parseArg("--image", None))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--image", Some("file.zip")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--image", Some("pa|th/file.png")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--image", Some("file*.png")))
    }

    test("__console_input_parser_parseArg_rotate_valid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser

        parser.parseArg("--rotate", Some("90"))
        assert(parser.filters.last.isInstanceOf[RotateFilter])

        parser.parseArg("--rotate", Some("+90"))
        assert(parser.filters.last.isInstanceOf[RotateFilter])

        parser.parseArg("--rotate", Some("-90"))
        assert(parser.filters.last.isInstanceOf[RotateFilter])
    }

    test("__console_input_parser_parseArg_rotate_invalid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        assertThrows[InvalidArgumentValueException](parser.parseArg("--rotate", None))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--rotate", Some("+-90")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--rotate", Some("asdf")))
    }

    test("__console_input_parser_parseArg_scale_valid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser

        parser.parseArg("--scale", Some(".25"))
        assert(parser.filters.last.isInstanceOf[ScaleFilter])

        parser.parseArg("--scale", Some("0.25"))
        assert(parser.filters.last.isInstanceOf[ScaleFilter])

        parser.parseArg("--scale", Some("1"))
        assert(parser.filters.last.isInstanceOf[ScaleFilter])

        parser.parseArg("--scale", Some("4"))
        assert(parser.filters.last.isInstanceOf[ScaleFilter])
    }

    test("__console_input_parser_parseArg_scale_invalid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        assertThrows[InvalidArgumentValueException](parser.parseArg("--scale", None))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--scale", Some("asdf")))
    }

    test("__console_input_parser_parseArg_invert_valid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser

        parser.parseArg("--invert", None)
        assert(parser.filters.last.isInstanceOf[InvertFilter])
    }

    test("__console_input_parser_parseArg_invert_invalid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        assertThrows[InvalidArgumentValueException](parser.parseArg("--invert", Some(" ")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--invert", Some("1")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--invert", Some("asdf")))
    }

    test("__console_input_parser_parseArg_flip_valid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser

        parser.parseArg("--flip", Some("x"))
        assert(parser.filters.last.isInstanceOf[FlipFilter])

        parser.parseArg("--flip", Some("X"))
        assert(parser.filters.last.isInstanceOf[FlipFilter])

        parser.parseArg("--flip", Some("y"))
        assert(parser.filters.last.isInstanceOf[FlipFilter])

        parser.parseArg("--flip", Some("Y"))
        assert(parser.filters.last.isInstanceOf[FlipFilter])
    }

    test("__console_input_parser_parseArg_flip_invalid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        assertThrows[InvalidArgumentValueException](parser.parseArg("--flip", None))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--flip", Some("z")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--flip", Some("1")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--flip", Some("asdf")))
    }

    test("__console_input_parser_parseArg_brightness_valid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser

        parser.parseArg("--brightness", Some("100"))
        assert(parser.filters.last.isInstanceOf[BrightnessFilter])

        parser.parseArg("--brightness", Some("+100"))
        assert(parser.filters.last.isInstanceOf[BrightnessFilter])

        parser.parseArg("--brightness", Some("-100"))
        assert(parser.filters.last.isInstanceOf[BrightnessFilter])
    }

    test("__console_input_parser_parseArg_brightness_invalid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        assertThrows[InvalidArgumentValueException](parser.parseArg("--brightness", None))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--brightness", Some("+-100")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--brightness", Some("asdf")))
    }

    test("__console_input_parser_parseArg_outputConsole_valid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser

        parser.parseArg("--output-console", None)
        assert(parser.renderers.last.isInstanceOf[ConsoleRenderer])
    }

    test("__console_input_parser_parseArg_outputConsole_invalid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        assertThrows[InvalidArgumentValueException](parser.parseArg("--output-console", Some(" ")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--output-console", Some("1")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--output-console", Some("asdf")))
    }

    test("__console_input_parser_parseArg_outputFile_valid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser

        parser.parseArg("--output-file", Some("file.txt"))
        assert(parser.renderers.last.isInstanceOf[FileRenderer])

        parser.parseArg("--output-file", Some("../file.txt"))
        assert(parser.renderers.last.isInstanceOf[FileRenderer])

        parser.parseArg("--output-file", Some("/root/file.txt"))
        assert(parser.renderers.last.isInstanceOf[FileRenderer])
    }

    test("__console_input_parser_parseArg_outputFile_invalid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        assertThrows[InvalidArgumentValueException](parser.parseArg("--output-file", None))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--output-file", Some("pa|th/file.txt")))
        assertThrows[InvalidArgumentValueException](parser.parseArg("--output-file", Some("file*.txt")))
    }

    test("__console_input_parser_parseArg_unknown_arg__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        assertThrows[UnknownArgumentException](parser.parseArg("asdf", None))
        assertThrows[UnknownArgumentException](parser.parseArg("--someOtherArg", Some("value")))
        assertThrows[UnknownArgumentException](parser.parseArg("--someOtherArg", None))
    }

    test("__console_input_parser_setup_valid__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        val args: List[String] = List("--image", "file.png", "--output-console", "--invert", "--flip", "x")

        parser.setup(args.toArray)

        assert(parser.loader.isInstanceOf[PngFileLoader])
        assert(parser.converter.isInstanceOf[SimpleAsciifier])
        assert(parser.filters.length == 2)
        assert(parser.filters.head.isInstanceOf[InvertFilter])
        assert(parser.filters.last.isInstanceOf[FlipFilter])
        assert(parser.renderers.length == 1)
        assert(parser.renderers.last.isInstanceOf[ConsoleRenderer])

        parser.setup((args ++ List("--output-file", "out.txt", "--rotate", "-90")).toArray)

        assert(parser.loader.isInstanceOf[PngFileLoader])
        assert(parser.converter.isInstanceOf[SimpleAsciifier])
        assert(parser.filters.length == 3)
        assert(parser.filters.head.isInstanceOf[InvertFilter])
        assert(parser.filters.tail.head.isInstanceOf[FlipFilter])
        assert(parser.filters.last.isInstanceOf[RotateFilter])
        assert(parser.renderers.length == 2)
        assert(parser.renderers.head.isInstanceOf[ConsoleRenderer])
        assert(parser.renderers.last.isInstanceOf[FileRenderer])
    }

    test("__console_input_parser_setup_invalid_unknown_arg__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        val args: List[String] = List("--image", "file.png", "--doSomething", "--output-console")

        assertThrows[UnknownArgumentException](parser.setup(args.toArray))
    }

    test("__console_input_parser_setup_invalid_invalid_value__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        val args: List[String] = List("--image", "--flip", "--output-console")

        assertThrows[InvalidArgumentValueException](parser.setup(args.toArray))
    }

    test("__console_input_parser_setup_invalid_missing_mandatory__")
    {
        val parser: ConsoleInputParser = new ConsoleInputParser
        var args: List[String] = List("--image", "file.jpg", "--invert")

        assertThrows[MissingMandatoryArgumentException](parser.setup(args.toArray))

        args = List("--invert", "--output-console")
        assertThrows[MissingMandatoryArgumentException](parser.setup(args.toArray))

        args = List("--invert", "--output-file", "out.txt")
        assertThrows[MissingMandatoryArgumentException](parser.setup(args.toArray))

        args = List("--output-console", "--output-file", "out.txt")
        assertThrows[MissingMandatoryArgumentException](parser.setup(args.toArray))
    }

    test("__console_input_parser_apply__")
    {
        val args: List[String] = List("--image", "file.png", "--output-console", "--invert", "--flip", "x")
        val parser: InputParser = ConsoleInputParser(args.toArray)

        assert(parser.loader.isInstanceOf[PngFileLoader])
        assert(parser.converter.isInstanceOf[SimpleAsciifier])
        assert(parser.filters.length == 2)
        assert(parser.filters.head.isInstanceOf[InvertFilter])
        assert(parser.filters.last.isInstanceOf[FlipFilter])
        assert(parser.renderers.length == 1)
        assert(parser.renderers.last.isInstanceOf[ConsoleRenderer])
    }

    test("__input_parser_exceptions__")
    {
        // without this, code coverage is very poor
        assert((new UnknownArgumentException).getMessage == "")
        assert((new InvalidArgumentValueException).getMessage == "")
        assert((new MissingMandatoryArgumentException).getMessage == "")
    }
}
