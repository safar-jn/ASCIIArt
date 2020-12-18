package loader.file

import java.io.File
import model.{Image, Pixel, PixelGrid}
import org.scalatest.FunSuite

class PngFileLoaderTest extends FunSuite
{
    test("__PngFileLoader_valid__")
    {
        val res = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(255, 0, 0), Pixel(0, 255, 0), Pixel(0, 0, 255)),
                    Vector(Pixel(255, 255, 0), Pixel(255, 0, 255), Pixel(0, 255, 255)),
                    Vector(Pixel(0, 0, 0), Pixel(128, 128, 128), Pixel(255, 255, 255)),
                )
            )
        )

        assert(new PngFileLoader("src/resource/sample.png").load == res)
        assert(new PngFileLoader(new File(".").getCanonicalPath + "/src/resource/sample.png").load == res)
    }

    test("__PngFileLoader_invalid__")
    {
        assertThrows[IllegalArgumentException](new PngFileLoader("""C:\file.gif"""))
        assertThrows[IllegalArgumentException](new PngFileLoader("""C:\file.jpg"""))
        assertThrows[IllegalArgumentException](new PngFileLoader("""C:\file.jpeg"""))
        assertThrows[IllegalArgumentException](new PngFileLoader("""C:\file.txt"""))
        assertThrows[FileDoesNotExistException](new PngFileLoader("""asdf_1234_.png""").load)
    }
}
