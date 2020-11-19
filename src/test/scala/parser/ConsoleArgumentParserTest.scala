package parser

import main.Config
import org.scalatest.FunSuite

class ConsoleArgumentParserTest extends FunSuite
{
    test("parseSingle--image--valid")
    {
        var arg: ConsoleArgument = ConsoleArgumentParser.parseSingle("--image:file.jpg")
        assert(arg.isInstanceOf[ImageArgument] && arg.value == "file.jpg")

        arg = ConsoleArgumentParser.parseSingle("--image:file.jpeg")
        assert(arg.isInstanceOf[ImageArgument] && arg.value == "file.jpeg")

        arg = ConsoleArgumentParser.parseSingle("--image:file.png")
        assert(arg.isInstanceOf[ImageArgument] && arg.value == "file.png")

        arg = ConsoleArgumentParser.parseSingle("--image:file.gif")
        assert(arg.isInstanceOf[ImageArgument] && arg.value == "file.gif")

        arg = ConsoleArgumentParser.parseSingle("--image:../file.gif")
        assert(arg.isInstanceOf[ImageArgument] && arg.value == "../file.gif")

        arg = ConsoleArgumentParser.parseSingle("--image:C:\\file.gif")
        assert(arg.isInstanceOf[ImageArgument] && arg.value == "C:\\file.gif")

        arg = ConsoleArgumentParser.parseSingle("--image:/root/file.gif")
        assert(arg.isInstanceOf[ImageArgument] && arg.value == "/root/file.gif")
    }

    test("parseSingle--image--invalid")
    {
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--image:"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--image:file.zip"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--image:pa|th/file.png"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--image:file*.png"))
    }

    test("parseSingle--rotate--valid")
    {
        var arg: ConsoleArgument = ConsoleArgumentParser.parseSingle("--rotate:90")
        assert(arg.isInstanceOf[RotateArgument] && arg.value == 90)

        arg = ConsoleArgumentParser.parseSingle("--rotate:+90")
        assert(arg.isInstanceOf[RotateArgument] && arg.value == 90)

        arg = ConsoleArgumentParser.parseSingle("--rotate:-90")
        assert(arg.isInstanceOf[RotateArgument] && arg.value == -90)
    }

    test("parseSingle--rotate--invalid")
    {
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--rotate:"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--rotate:+-90"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--rotate:asdf"))
    }

    test("parseSingle--scale--valid")
    {
        var arg: ConsoleArgument = ConsoleArgumentParser.parseSingle("--scale:.25")
        assert(arg.isInstanceOf[ScaleArgument] && arg.value == 0.25)

        arg = ConsoleArgumentParser.parseSingle("--scale:0.25")
        assert(arg.isInstanceOf[ScaleArgument] && arg.value == 0.25)

        arg = ConsoleArgumentParser.parseSingle("--scale:1")
        assert(arg.isInstanceOf[ScaleArgument] && arg.value == 1.0)

        arg = ConsoleArgumentParser.parseSingle("--scale:4")
        assert(arg.isInstanceOf[ScaleArgument] && arg.value == 4.0)
    }

    test("parseSingle--scale--invalid")
    {
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--scale:"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--scale:0.5"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--scale:.5"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--scale:2"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--scale:asdf"))
    }

    test("parseSingle--invert--valid")
    {
        assert(ConsoleArgumentParser.parseSingle("--invert:") == InvertArgument)
    }

    test("parseSingle--invert--invalid")
    {
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--invert:10"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--invert:asdf"))
    }

    test("parseSingle--flip--valid")
    {
        var arg: ConsoleArgument = ConsoleArgumentParser.parseSingle("--flip:x")
        assert(arg.isInstanceOf[FlipArgument] && arg.value == 'x')

        arg = ConsoleArgumentParser.parseSingle("--flip:X")
        assert(arg.isInstanceOf[FlipArgument] && arg.value == 'x')

        arg = ConsoleArgumentParser.parseSingle("--flip:y")
        assert(arg.isInstanceOf[FlipArgument] && arg.value == 'y')

        arg = ConsoleArgumentParser.parseSingle("--flip:Y")
        assert(arg.isInstanceOf[FlipArgument] && arg.value == 'y')
    }

    test("parseSingle--flip--invalid")
    {
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--flip:"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--flip:z"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--flip:asdf"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--flip:0"))
    }

    test("parseSingle--brightness--valid")
    {
        var arg: ConsoleArgument = ConsoleArgumentParser.parseSingle("--brightness:100")
        assert(arg.isInstanceOf[BrightnessArgument] && arg.value == 100)

        arg = ConsoleArgumentParser.parseSingle("--brightness:+100")
        assert(arg.isInstanceOf[BrightnessArgument] && arg.value == 100)

        arg = ConsoleArgumentParser.parseSingle("--brightness:-100")
        assert(arg.isInstanceOf[BrightnessArgument] && arg.value == 0)

        arg = ConsoleArgumentParser.parseSingle("--brightness:1000")
        assert(arg.isInstanceOf[BrightnessArgument] && arg.value == 255)
    }

    test("parseSingle--brightness--invalid")
    {
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--brightness:"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--brightness:+-100"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--brightness:asdf"))
    }

    test("parseSingle--outputConsole--valid")
    {
        assert(ConsoleArgumentParser.parseSingle("--output-console:") == OutputConsoleArgument)
    }

    test("parseSingle--outputConsole--invalid")
    {
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--output-console:10"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--output-console:asdf"))
    }

    test("parseSingle--outputFile--valid")
    {
        var arg: ConsoleArgument = ConsoleArgumentParser.parseSingle("--output-file:file.txt")
        assert(arg.isInstanceOf[OutputFileArgument] && arg.value == "file.txt")

        arg = ConsoleArgumentParser.parseSingle("--output-file:../file.txt")
        assert(arg.isInstanceOf[OutputFileArgument] && arg.value == "../file.txt")

        arg = ConsoleArgumentParser.parseSingle("--output-file:/root/file.txt")
        assert(arg.isInstanceOf[OutputFileArgument] && arg.value == "/root/file.txt")
    }

    test("parseSingle--outputFile--invalid")
    {
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--output-file:"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--output-file:file.png"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--image:pa|th/file.txt"))
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseSingle("--image:file*.txt"))
    }

    test("parseSingle--unknownArgument")
    {
        assertThrows[UnknownArgumentException](ConsoleArgumentParser.parseSingle("--someOtherArg:value"))
        assertThrows[UnknownArgumentException](ConsoleArgumentParser.parseSingle("asdf"))
    }

    test("parseMultiple--valid")
    {
        var args: List[String] = List("--image", "file.png", "--output-console")
        assert(ConsoleArgumentParser.parseMultiple(args).length == 2)

        args = args.appended("--flip").appended("x")
        assert(ConsoleArgumentParser.parseMultiple(args).length == 3)

        args = args.appended("--invert")
        assert(ConsoleArgumentParser.parseMultiple(args).length == 4)

        args = args.appended("--invert")
        assert(ConsoleArgumentParser.parseMultiple(args).length == 5)

        args = List("--image", "file.png", "--output-file", "file.txt")
        assert(ConsoleArgumentParser.parseMultiple(args).length == 2)
    }

    test("parseMultiple--invalid--unknownArgument")
    {
        val args: List[String] = List("--image", "file.png", "--doSomething", "--output-console")
        assertThrows[UnknownArgumentException](ConsoleArgumentParser.parseMultiple(args))
    }

    test("parseMultiple--invalid--illegalValue")
    {
        val args: List[String] = List("--image", "--flip", "--output-console")
        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseMultiple(args))
    }

    test("getConfig--valid")
    {
        var args: List[ConsoleArgument] = List(ImageArgument("file.jpg"), InvertArgument, OutputConsoleArgument)
        var conf: Config = ConsoleArgumentParser.getConfig(args)
        assert(conf.filters.length == 1)
        assert(conf.writers.length == 1)

        args = List(ImageArgument("file.jpg"), FlipArgument('x'), RotateArgument(10), InvertArgument, OutputConsoleArgument)
        conf = ConsoleArgumentParser.getConfig(args)
        assert(conf.filters.length == 3)
        assert(conf.writers.length == 1)
    }

    test("getConfig--valid--duplicateArguments")
    {
        var args: List[ConsoleArgument] = List(ImageArgument("file.jpg"), InvertArgument, InvertArgument, OutputConsoleArgument)
        var conf: Config = ConsoleArgumentParser.getConfig(args)
        assert(conf.filters.length == 1)
        assert(conf.writers.length == 1)

        args = List(ImageArgument("file.jpg"), FlipArgument('x'), FlipArgument('x'), OutputConsoleArgument)
        conf = ConsoleArgumentParser.getConfig(args)
        assert(conf.filters.length == 2)
        assert(conf.writers.length == 1)

        args = List(ImageArgument("file.jpg"), OutputConsoleArgument, OutputConsoleArgument)
        conf = ConsoleArgumentParser.getConfig(args)
        assert(conf.filters.isEmpty)
        assert(conf.writers.length == 1)

        args = List(ImageArgument("file.jpg"), OutputConsoleArgument, OutputFileArgument("file.txt"))
        conf = ConsoleArgumentParser.getConfig(args)
        assert(conf.filters.isEmpty)
        assert(conf.writers.length == 2)

        args = List(ImageArgument("file.jpg"), FlipArgument('x'), FlipArgument('y'), OutputConsoleArgument)
        conf = ConsoleArgumentParser.getConfig(args)
        assert(conf.filters.length == 2)
        assert(conf.writers.length == 1)

        import filter.RotateFilter
        args = List(ImageArgument("file.jpg"), RotateArgument(100), RotateArgument(150), OutputConsoleArgument)
        conf = ConsoleArgumentParser.getConfig(args)
        assert(conf.filters.length == 1)
        assert(conf.filters.last.asInstanceOf[RotateFilter].degrees == 150)
        assert(conf.writers.length == 1)
    }

    test("getConfig--invalid--missingMandatoryArgument")
    {
        var args: List[ConsoleArgument] = List(ImageArgument("file.jpg"), InvertArgument)
        assertThrows[MissingMandatoryArgumentException](ConsoleArgumentParser.getConfig(args))

        args = List(InvertArgument, OutputConsoleArgument)
        assertThrows[MissingMandatoryArgumentException](ConsoleArgumentParser.getConfig(args))

        args = List(InvertArgument, OutputFileArgument("file.txt"))
        assertThrows[MissingMandatoryArgumentException](ConsoleArgumentParser.getConfig(args))

        args = List(OutputConsoleArgument, OutputFileArgument("file.txt"))
        assertThrows[MissingMandatoryArgumentException](ConsoleArgumentParser.getConfig(args))
    }
}
