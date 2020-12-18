package filter

import model.{Image, Pixel, PixelGrid}
import org.scalatest.FunSuite

class ScaleFilterTest extends FunSuite
{
    test("__ScaleFilter_scale_valid__")
    {
        // todo when implemented
        val img: Image = Image(PixelGrid(Vector(Vector(Pixel(1)))))
        assertThrows[Exception](new ScaleFilter(1).applyTo(img))
    }

    test("__ScaleFilter_scale_invalid__")
    {
      assertThrows[IllegalArgumentException](new ScaleFilter(0.1))
      assertThrows[IllegalArgumentException](new ScaleFilter(.5))
      assertThrows[IllegalArgumentException](new ScaleFilter(10))
    }
}
