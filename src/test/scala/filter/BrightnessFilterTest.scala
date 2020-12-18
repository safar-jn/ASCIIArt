package filter

import model.{Image, Pixel, PixelGrid}
import org.scalatest.FunSuite

class BrightnessFilterTest extends FunSuite
{
    val img: Image = Image(
        PixelGrid(
            Vector(
                Vector(Pixel(1), Pixel(2), Pixel(3)),
                Vector(Pixel(4), Pixel(5), Pixel(6))
            )
        )
    )

    test("__BrightnessFilter_brightness_in_bounds__")
    {
        val filtered: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(51), Pixel(52), Pixel(53)),
                    Vector(Pixel(54), Pixel(55), Pixel(56))
                )
            )
        )

        assert(new BrightnessFilter(50).applyTo(img) == filtered)
    }

    test("__BrightnessFilter_brightness_out_of_lower_bound__")
    {
        val filtered: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(0), Pixel(0), Pixel(0)),
                    Vector(Pixel(0), Pixel(0), Pixel(0))
                )
            )
        )

        assert(new BrightnessFilter(-1000).applyTo(img) == filtered)
    }

    test("__BrightnessFilter_brightness_out_of_upper_bound__")
    {
        val filtered: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(255), Pixel(255), Pixel(255)),
                    Vector(Pixel(255), Pixel(255), Pixel(255))
                )
            )
        )

        assert(new BrightnessFilter(1000).applyTo(img) == filtered)
    }
}
