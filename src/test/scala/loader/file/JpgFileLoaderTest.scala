package loader.file

import java.io.File
import model.{Image, Pixel, PixelGrid}
import org.scalatest.FunSuite

class JpgFileLoaderTest extends FunSuite
{
    test("__JpgFileLoader_valid__")
    {
        val res = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(254, 0, 0), Pixel(0, 255, 1), Pixel(0, 0, 254)),
                    Vector(Pixel(255, 254, 1), Pixel(255, 0, 254), Pixel(0, 255, 255)),
                    Vector(Pixel(0, 0, 0), Pixel(128, 128, 128), Pixel(255, 255, 255)),
                )
            )
        )

        assert(new JpgFileLoader("src/resource/sample.jpg").load == res)
        assert(new JpgFileLoader("src/resource/sample.jpeg").load == res)
        assert(new JpgFileLoader(new File(".").getCanonicalPath + "/src/resource/sample.jpg").load == res)

    }

    test("__JpgFileLoader_invalid__")
    {
        assertThrows[IllegalArgumentException](new JpgFileLoader("""C:\file.gif"""))
        assertThrows[IllegalArgumentException](new JpgFileLoader("""C:\file.png"""))
        assertThrows[IllegalArgumentException](new JpgFileLoader("""C:\file.txt"""))
        assertThrows[FileDoesNotExistException](new JpgFileLoader("""asdf_1234_.jpg""").load)
    }
}
