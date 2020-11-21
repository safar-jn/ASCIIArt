package filter

import model.{Image, Pixel}
import org.scalatest.FunSuite

class BrightnessFilterTest extends FunSuite
{
    var img: Image = new Image(
        Vector(
            Vector(new Pixel(1), new Pixel(2), new Pixel(3)),
            Vector(new Pixel(4), new Pixel(5), new Pixel(6))
        )
    )

    test("__brightness_in_bounds__")
    {
        img = new BrightnessFilter(50).applyTo(img)
        val res: Image = new Image(
            Vector(
                Vector(new Pixel(51), new Pixel(52), new Pixel(53)),
                Vector(new Pixel(54), new Pixel(55), new Pixel(56))
            )
        )

        assert(img == res)
    }

    test("__brightness_out_of_lower_bound__")
    {
        img = new BrightnessFilter(-1000).applyTo(img)
        val res: Image = new Image(
            Vector(
                Vector(new Pixel(0), new Pixel(0), new Pixel(0)),
                Vector(new Pixel(0), new Pixel(0), new Pixel(0))
            )
        )

        assert(img == res)
    }

    test("__brightness_out_of_upper_bound__")
    {
        img = new BrightnessFilter(1000).applyTo(img)
        val res: Image = new Image(
            Vector(
                Vector(new Pixel(255), new Pixel(255), new Pixel(255)),
                Vector(new Pixel(255), new Pixel(255), new Pixel(255))
            )
        )

        assert(img == res)
    }
}
