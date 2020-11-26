package loader.file

import java.io.File
import model.{Image, Pixel, PixelGrid}
import org.scalatest.FunSuite

class GifFileLoaderTest extends FunSuite
{
    test("__gif_file_loader_valid__")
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

        assert(new GifFileLoader("src/resource/sample.gif").load == res)
        assert(new GifFileLoader(new File(".").getCanonicalPath + "/src/resource/sample.gif").load == res)
    }

    test("__gif_file_loader_invalid__")
    {
        assertThrows[IllegalArgumentException](new GifFileLoader("""C:\file.jpg"""))
        assertThrows[IllegalArgumentException](new GifFileLoader("""C:\file.jpeg"""))
        assertThrows[IllegalArgumentException](new GifFileLoader("""C:\file.png"""))
        assertThrows[IllegalArgumentException](new GifFileLoader("""C:\file.txt"""))
        assertThrows[FileDoesNotExistException](new GifFileLoader("""asdf.gif""").load)
    }

    test("__file_loader_FileDoesNotExistException__")
    {
        // without this, code coverage is very poor
        assert((new FileDoesNotExistException).getMessage == "")
    }
}
