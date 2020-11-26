package filter

import model.{Image, Pixel, PixelGrid}
import org.scalatest.FunSuite

class ScaleFilterTest extends FunSuite
{
    test("__scale_valid__")
    {
        val img: Image = Image(PixelGrid(Vector(Vector(Pixel(1)))))
        assertThrows[Exception](new ScaleFilter(1).applyTo(img))
    }

    test("__scale_invalid__")
    {
      assertThrows[IllegalArgumentException](new ScaleFilter(0.1))
      assertThrows[IllegalArgumentException](new ScaleFilter(.5))
      assertThrows[IllegalArgumentException](new ScaleFilter(10))
    }
}
