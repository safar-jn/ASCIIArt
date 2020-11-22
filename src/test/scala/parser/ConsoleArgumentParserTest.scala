/**
 * OTESTOVAT SETUP poradne!!! -> podle me bude broken kdyz bude posledni argument s value -> otestovat
 */


//package parser
//
//import main.Config
//import filter._
//import renderer._
//import org.scalatest.FunSuite
//
//class ConsoleArgumentParserTest extends FunSuite
//{
//    test("parse--image--valid")
//    {
//        var arg: ConsoleArgument = ConsoleArgumentParser.parse("--image:file.jpg")
//        assert(arg.isInstanceOf[ImageArgument] && arg.value == "file.jpg")
//
//        arg = ConsoleArgumentParser.parse("--image:file.jpeg")
//        assert(arg.isInstanceOf[ImageArgument] && arg.value == "file.jpeg")
//
//        arg = ConsoleArgumentParser.parse("--image:file.png")
//        assert(arg.isInstanceOf[ImageArgument] && arg.value == "file.png")
//
//        arg = ConsoleArgumentParser.parse("--image:file.gif")
//        assert(arg.isInstanceOf[ImageArgument] && arg.value == "file.gif")
//
//        arg = ConsoleArgumentParser.parse("--image:../file.gif")
//        assert(arg.isInstanceOf[ImageArgument] && arg.value == "../file.gif")
//
//        arg = ConsoleArgumentParser.parse("--image:C:\\file.gif")
//        assert(arg.isInstanceOf[ImageArgument] && arg.value == "C:\\file.gif")
//
//        arg = ConsoleArgumentParser.parse("--image:/root/file.gif")
//        assert(arg.isInstanceOf[ImageArgument] && arg.value == "/root/file.gif")
//    }
//
//    test("parse--image--invalid")
//    {
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--image:"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--image:file.zip"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--image:pa|th/file.png"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--image:file*.png"))
//    }
//
//    test("parse--rotate--valid")
//    {
//        var arg: ConsoleArgument = ConsoleArgumentParser.parse("--rotate:90")
//        assert(arg.isInstanceOf[RotateArgument] && arg.value == 90)
//
//        arg = ConsoleArgumentParser.parse("--rotate:+90")
//        assert(arg.isInstanceOf[RotateArgument] && arg.value == 90)
//
//        arg = ConsoleArgumentParser.parse("--rotate:-90")
//        assert(arg.isInstanceOf[RotateArgument] && arg.value == -90)
//    }
//
//    test("parse--rotate--invalid")
//    {
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--rotate:"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--rotate:+-90"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--rotate:asdf"))
//    }
//
//    test("parse--scale--valid")
//    {
//        var arg: ConsoleArgument = ConsoleArgumentParser.parse("--scale:.25")
//        assert(arg.isInstanceOf[ScaleArgument] && arg.value == 0.25)
//
//        arg = ConsoleArgumentParser.parse("--scale:0.25")
//        assert(arg.isInstanceOf[ScaleArgument] && arg.value == 0.25)
//
//        arg = ConsoleArgumentParser.parse("--scale:1")
//        assert(arg.isInstanceOf[ScaleArgument] && arg.value == 1.0)
//
//        arg = ConsoleArgumentParser.parse("--scale:4")
//        assert(arg.isInstanceOf[ScaleArgument] && arg.value == 4.0)
//    }
//
//    test("parse--scale--invalid")
//    {
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--scale:"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--scale:0.5"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--scale:.5"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--scale:2"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--scale:asdf"))
//    }
//
//    test("parse--invert--valid")
//    {
//        assert(ConsoleArgumentParser.parse("--invert:") == InvertArgument)
//    }
//
//    test("parse--invert--invalid")
//    {
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--invert:10"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--invert:asdf"))
//    }
//
//    test("parse--flip--valid")
//    {
//        var arg: ConsoleArgument = ConsoleArgumentParser.parse("--flip:x")
//        assert(arg.isInstanceOf[FlipArgument] && arg.value == 'x')
//
//        arg = ConsoleArgumentParser.parse("--flip:X")
//        assert(arg.isInstanceOf[FlipArgument] && arg.value == 'x')
//
//        arg = ConsoleArgumentParser.parse("--flip:y")
//        assert(arg.isInstanceOf[FlipArgument] && arg.value == 'y')
//
//        arg = ConsoleArgumentParser.parse("--flip:Y")
//        assert(arg.isInstanceOf[FlipArgument] && arg.value == 'y')
//    }
//
//    test("parse--flip--invalid")
//    {
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--flip:"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--flip:z"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--flip:asdf"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--flip:0"))
//    }
//
//    test("parse--brightness--valid")
//    {
//        var arg: ConsoleArgument = ConsoleArgumentParser.parse("--brightness:100")
//        assert(arg.isInstanceOf[BrightnessArgument] && arg.value == 100)
//
//        arg = ConsoleArgumentParser.parse("--brightness:+100")
//        assert(arg.isInstanceOf[BrightnessArgument] && arg.value == 100)
//
//        arg = ConsoleArgumentParser.parse("--brightness:-100")
//        assert(arg.isInstanceOf[BrightnessArgument] && arg.value == 0)
//
//        arg = ConsoleArgumentParser.parse("--brightness:1000")
//        assert(arg.isInstanceOf[BrightnessArgument] && arg.value == 255)
//    }
//
//    test("parse--brightness--invalid")
//    {
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--brightness:"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--brightness:+-100"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--brightness:asdf"))
//    }
//
//    test("parse--outputConsole--valid")
//    {
//        assert(ConsoleArgumentParser.parse("--output-console:") == OutputConsoleArgument)
//    }
//
//    test("parse--outputConsole--invalid")
//    {
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--output-console:10"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--output-console:asdf"))
//    }
//
//    test("parse--outputFile--valid")
//    {
//        var arg: ConsoleArgument = ConsoleArgumentParser.parse("--output-file:file.txt")
//        assert(arg.isInstanceOf[OutputFileArgument] && arg.value == "file.txt")
//
//        arg = ConsoleArgumentParser.parse("--output-file:../file.txt")
//        assert(arg.isInstanceOf[OutputFileArgument] && arg.value == "../file.txt")
//
//        arg = ConsoleArgumentParser.parse("--output-file:/root/file.txt")
//        assert(arg.isInstanceOf[OutputFileArgument] && arg.value == "/root/file.txt")
//    }
//
//    test("parse--outputFile--invalid")
//    {
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--output-file:"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--output-file:file.png"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--image:pa|th/file.txt"))
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parse("--image:file*.txt"))
//    }
//
//    test("parse--unknownArgument")
//    {
//        assertThrows[UnknownArgumentException](ConsoleArgumentParser.parse("--someOtherArg:value"))
//        assertThrows[UnknownArgumentException](ConsoleArgumentParser.parse("asdf"))
//    }
//
//    test("parseMultiple--valid")
//    {
//        var args: List[String] = List("--image", "file.png", "--output-console")
//        assert(ConsoleArgumentParser.parseMultiple(args).length == 2)
//
//        args = args.appended("--flip").appended("x")
//        assert(ConsoleArgumentParser.parseMultiple(args).length == 3)
//
//        args = args.appended("--invert")
//        assert(ConsoleArgumentParser.parseMultiple(args).length == 4)
//
//        args = args.appended("--invert")
//        assert(ConsoleArgumentParser.parseMultiple(args).length == 5)
//
//        args = List("--image", "file.png", "--output-file", "file.txt")
//        assert(ConsoleArgumentParser.parseMultiple(args).length == 2)
//    }
//
//    test("parseMultiple--invalid--unknownArgument")
//    {
//        val args: List[String] = List("--image", "file.png", "--doSomething", "--output-console")
//        assertThrows[UnknownArgumentException](ConsoleArgumentParser.parseMultiple(args))
//    }
//
//    test("parseMultiple--invalid--illegalValue")
//    {
//        val args: List[String] = List("--image", "--flip", "--output-console")
//        assertThrows[InvalidArgumentValueException](ConsoleArgumentParser.parseMultiple(args))
//    }
//
//    test("getConfig--valid")
//    {
//        var args: List[ConsoleArgument] = List(ImageArgument("file.jpg"), InvertArgument, OutputConsoleArgument)
//        var conf: Config = ConsoleArgumentParser.getConfig(args)
//        assert(conf.filters.length == 1)
//        assert(conf.filters.last.isInstanceOf[InvertFilter])
//        assert(conf.writers.length == 1)
//        assert(conf.writers.last.isInstanceOf[ConsoleRenderer])
//
//        args = List(ImageArgument("file.jpg"), FlipArgument('x'), RotateArgument(10), InvertArgument, OutputConsoleArgument)
//        conf = ConsoleArgumentParser.getConfig(args)
//        assert(conf.filters.length == 3)
//        assert(conf.writers.length == 1)
//    }
//
//    test("getConfig--valid--duplicateArguments")
//    {
//        var args: List[ConsoleArgument] = List(ImageArgument("file.jpg"), InvertArgument, InvertArgument, OutputConsoleArgument)
//        var conf: Config = ConsoleArgumentParser.getConfig(args)
//        assert(conf.filters.length == 1)
//        assert(conf.writers.length == 1)
//
//        args = List(ImageArgument("file.jpg"), FlipArgument('x'), FlipArgument('x'), OutputConsoleArgument)
//        conf = ConsoleArgumentParser.getConfig(args)
//        assert(conf.filters.length == 1)
//        assert(conf.writers.length == 1)
//
//        args = List(ImageArgument("file.jpg"), OutputConsoleArgument, OutputConsoleArgument)
//        conf = ConsoleArgumentParser.getConfig(args)
//        assert(conf.filters.isEmpty)
//        assert(conf.writers.length == 1)
//
//        args = List(ImageArgument("file.jpg"), OutputConsoleArgument, OutputFileArgument("file.txt"))
//        conf = ConsoleArgumentParser.getConfig(args)
//        assert(conf.filters.isEmpty)
//        assert(conf.writers.length == 2)
//
//        args = List(ImageArgument("file.jpg"), FlipArgument('x'), FlipArgument('y'), OutputConsoleArgument)
//        conf = ConsoleArgumentParser.getConfig(args)
//        assert(conf.filters.length == 2)
//        assert(conf.writers.length == 1)
//
//        args = List(ImageArgument("file.jpg"), RotateArgument(100), RotateArgument(150), OutputConsoleArgument)
//        conf = ConsoleArgumentParser.getConfig(args)
//        assert(conf.filters.length == 1)
//        assert(conf.filters.last.asInstanceOf[RotateFilter].degrees == 150)
//        assert(conf.writers.length == 1)
//    }
//
//    test("getConfig--invalid--missingMandatoryArgument")
//    {
//        var args: List[ConsoleArgument] = List(ImageArgument("file.jpg"), InvertArgument)
//        assertThrows[MissingMandatoryArgumentException](ConsoleArgumentParser.getConfig(args))
//
//        args = List(InvertArgument, OutputConsoleArgument)
//        assertThrows[MissingMandatoryArgumentException](ConsoleArgumentParser.getConfig(args))
//
//        args = List(InvertArgument, OutputFileArgument("file.txt"))
//        assertThrows[MissingMandatoryArgumentException](ConsoleArgumentParser.getConfig(args))
//
//        args = List(OutputConsoleArgument, OutputFileArgument("file.txt"))
//        assertThrows[MissingMandatoryArgumentException](ConsoleArgumentParser.getConfig(args))
//    }
//}
