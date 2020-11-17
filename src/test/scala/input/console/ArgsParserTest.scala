package input.console

import org.scalatest.FunSuite

class ArgsParserTest extends FunSuite
{
    val argsParser: ArgsParser = new ArgsParser

    test("parseSingle--valid")
    {
        assert(argsParser.parseSingle("--image:file.png").isInstanceOf[ImageArgument])
        assert(argsParser.parseSingle("--rotate:90").isInstanceOf[RotateArgument])
        assert(argsParser.parseSingle("--scale:1").isInstanceOf[ScaleArgument])
        assert(argsParser.parseSingle("--invert:") == InvertArgument)
        assert(argsParser.parseSingle("--flip:x").isInstanceOf[FlipArgument])
        assert(argsParser.parseSingle("--brightness:255").isInstanceOf[BrightnessArgument])
        assert(argsParser.parseSingle("--output-console:") == OutputConsoleArgument)
        assert(argsParser.parseSingle("--output-file:file.txt").isInstanceOf[OutputFileArgument])
    }

    test("parseSingle--unknown")
    {
        assertThrows[UnknownArgumentException](argsParser.parseSingle("--someOtherArg:value"))
        assertThrows[UnknownArgumentException](argsParser.parseSingle("asdf"))
    }

    test("parseSingle--invalid")
    {
        assertThrows[IllegalArgumentException](argsParser.parseSingle("--image:"))
        assertThrows[IllegalArgumentException](argsParser.parseSingle("--flip:10"))
    }

    test("parseMultiple--valid")
    {
        var args: List[String] = List("--image", "file.png", "--output-console")
        assert(argsParser.parseMultiple(args).length == 2)

        args = args.appended("--flip").appended("x")
        assert(argsParser.parseMultiple(args).length == 3)

        args = args.appended("--invert")
        assert(argsParser.parseMultiple(args).length == 4)

        args = List("--image", "file.png", "--output-file", "file.txt")
        assert(argsParser.parseMultiple(args).length == 2)
    }

    test("parseMultiple--invalid--missingMandatoryArg")
    {
        var args: List[String] = List("--image", "file.png")
        assertThrows[MissingMandatoryArgumentException](argsParser.parseMultiple(args))

        args = List("--output-console")
        assertThrows[MissingMandatoryArgumentException](argsParser.parseMultiple(args))

        args = args.appended("--brightness").appended("255")
        assertThrows[MissingMandatoryArgumentException](argsParser.parseMultiple(args))

        args = List("--output-file", "file.txt")
        assertThrows[MissingMandatoryArgumentException](argsParser.parseMultiple(args))
    }

    test("parseMultiple--invalid--unknownArg")
    {
        val args: List[String] = List("--image", "file.png", "--doSomething", "--output-console")
        assertThrows[UnknownArgumentException](argsParser.parseMultiple(args))
    }

    test("parseMultiple--invalid--illegalVal")
    {
        val args: List[String] = List("--image", "--flip", "--output-console")
        assertThrows[IllegalArgumentException](argsParser.parseMultiple(args))
    }
}
