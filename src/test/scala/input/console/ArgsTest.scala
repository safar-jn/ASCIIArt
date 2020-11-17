package input.console

import org.scalatest.FunSuite

class ArgsTest extends FunSuite
{
    test("ImageArgument--valid--path={DOS, absolute}")
    {
        assert(ImageArgument("C:\\Documents\\Summer2018.pdf").path == "C:\\Documents\\Summer2018.pdf")
        assert(ImageArgument("C:\\Documents\\").path == "C:\\Documents\\")
        assert(ImageArgument("C:\\Documents/").path == "C:\\Documents/")
        assert(ImageArgument("C:/Documents/").path == "C:/Documents/")
        assert(ImageArgument("\\Program Files\\StringFinder.exe").path == "\\Program Files\\StringFinder.exe")
    }

    test("ImageArgument--valid--path={DOS, relative}")
    {
        assert(ImageArgument("2018\\January.xlsx").path == "2018\\January.xlsx")
        assert(ImageArgument("January.xlsx").path == "January.xlsx")
        assert(ImageArgument("..\\Publications\\TravelBrochure.pdf").path == "..\\Publications\\TravelBrochure.pdf")
        assert(ImageArgument("C:Documents\\Summer2018.pdf").path == "C:Documents\\Summer2018.pdf")
    }

    test("ImageArgument--valid--path={UNC}")
    {
        assert(ImageArgument("\\\\system07\\C$\\").path == "\\\\system07\\C$\\")
        assert(ImageArgument("\\\\Server2\\Share\\Test\\Foo.txt").path == "\\\\Server2\\Share\\Test\\Foo.txt")
    }

    test("ImageArgument--valid--path={UNIX, absolute}")
    {
        assert(ImageArgument("/home/kt/abc.sql").path == "/home/kt/abc.sql")
        assert(ImageArgument("/").path == "/")
    }

    test("ImageArgument--valid--path={UNIX, relative}")
    {
        assert(ImageArgument("../..").path == "../..")
        assert(ImageArgument("abc").path == "abc")
        assert(ImageArgument("./abc").path == "./abc")
    }

    test("ImageArgument--invalid")
    {
        assertThrows[IllegalArgumentException](ImageArgument(""))
        assertThrows[IllegalArgumentException](ImageArgument("C:\\Documents\\\\Summer2018.pdf"))
        assertThrows[IllegalArgumentException](ImageArgument("C:\\Documents\\Summer|2018.pdf"))
        assertThrows[IllegalArgumentException](ImageArgument("//Documents/Summer2018.pdf"))
        assertThrows[IllegalArgumentException](ImageArgument("file<name"))
        assertThrows[IllegalArgumentException](ImageArgument("file>name"))
        assertThrows[IllegalArgumentException](ImageArgument("file\"name\""))
        assertThrows[IllegalArgumentException](ImageArgument("file?"))
        assertThrows[IllegalArgumentException](ImageArgument("file*"))
    }

    test("RotateArgument--valid")
    {
        assert(RotateArgument("90").degrees == 90)
        assert(RotateArgument("+90").degrees == 90)
        assert(RotateArgument("-90").degrees == -90)
    }

    test("RotateArgument--invalid")
    {
        assertThrows[IllegalArgumentException](RotateArgument("100.5"))
        assertThrows[IllegalArgumentException](RotateArgument("asdf"))
    }

    test("ScaleArgument--valid")
    {
        assert(ScaleArgument("0.25").scale == 0.25)
        assert(ScaleArgument(".25").scale == 0.25)
        assert(ScaleArgument("1").scale == 1)
        assert(ScaleArgument("4").scale == 4)
    }

    test("ScaleArgument--invalid")
    {
        assertThrows[IllegalArgumentException](ScaleArgument("0.5"))
        assertThrows[IllegalArgumentException](ScaleArgument("10"))
        assertThrows[IllegalArgumentException](ScaleArgument("asdf"))
    }

    // test("InvertArgument") -> nothing to test

    test("FlipArgument--valid")
    {
        assert(FlipArgument("x").axis == 'x')
        assert(FlipArgument("y").axis == 'y')
    }

    test("FlipArgument--invalid")
    {
        assertThrows[IllegalArgumentException](FlipArgument("z"))
        assertThrows[IllegalArgumentException](FlipArgument("10"))
        assertThrows[IllegalArgumentException](FlipArgument("asdf"))
    }

    test("BrightnessArgument--valid")
    {
        assert(BrightnessArgument("10").brightness == 10)
        assert(BrightnessArgument("+10").brightness == 10)
        assert(BrightnessArgument("-10").brightness == 0)
        assert(BrightnessArgument("1000").brightness == 255)
    }

    test("BrightnessArgument--invalid")
    {
        assertThrows[IllegalArgumentException](BrightnessArgument("100.5"))
        assertThrows[IllegalArgumentException](BrightnessArgument("asdf"))
    }

    // test("OutputConsoleArgument") -> nothing to test

    test("OutputFileArgument--valid--path={DOS, absolute}")
    {
        assert(OutputFileArgument("C:\\Documents\\Summer2018.pdf").path == "C:\\Documents\\Summer2018.pdf")
        assert(OutputFileArgument("C:\\Documents\\").path == "C:\\Documents\\")
        assert(OutputFileArgument("C:\\Documents/").path == "C:\\Documents/")
        assert(OutputFileArgument("C:/Documents/").path == "C:/Documents/")
        assert(OutputFileArgument("\\Program Files\\StringFinder.exe").path == "\\Program Files\\StringFinder.exe")
    }

    test("OutputFileArgument--valid--path={DOS, relative}")
    {
        assert(OutputFileArgument("2018\\January.xlsx").path == "2018\\January.xlsx")
        assert(OutputFileArgument("January.xlsx").path == "January.xlsx")
        assert(OutputFileArgument("..\\Publications\\TravelBrochure.pdf").path == "..\\Publications\\TravelBrochure.pdf")
        assert(OutputFileArgument("C:Documents\\Summer2018.pdf").path == "C:Documents\\Summer2018.pdf")
    }

    test("OutputFileArgument--valid--path={UNC}")
    {
        assert(OutputFileArgument("\\\\system07\\C$\\").path == "\\\\system07\\C$\\")
        assert(OutputFileArgument("\\\\Server2\\Share\\Test\\Foo.txt").path == "\\\\Server2\\Share\\Test\\Foo.txt")
    }

    test("OutputFileArgument--valid--path={UNIX, absolute}")
    {
        assert(OutputFileArgument("/home/kt/abc.sql").path == "/home/kt/abc.sql")
        assert(OutputFileArgument("/").path == "/")
    }

    test("OutputFileArgument--valid--path={UNIX, relative}")
    {
        assert(OutputFileArgument("../..").path == "../..")
        assert(OutputFileArgument("abc").path == "abc")
        assert(OutputFileArgument("./abc").path == "./abc")
    }

    test("OutputFileArgument--invalid")
    {
        assertThrows[IllegalArgumentException](OutputFileArgument(""))
        assertThrows[IllegalArgumentException](OutputFileArgument("C:\\Documents\\\\Summer2018.pdf"))
        assertThrows[IllegalArgumentException](OutputFileArgument("C:\\Documents\\Summer|2018.pdf"))
        assertThrows[IllegalArgumentException](OutputFileArgument("//Documents/Summer2018.pdf"))
        assertThrows[IllegalArgumentException](OutputFileArgument("file<name"))
        assertThrows[IllegalArgumentException](OutputFileArgument("file>name"))
        assertThrows[IllegalArgumentException](OutputFileArgument("file\"name\""))
        assertThrows[IllegalArgumentException](OutputFileArgument("file?"))
        assertThrows[IllegalArgumentException](OutputFileArgument("file*"))
    }
}
