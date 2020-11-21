package filter

import model.{Image, Pixel}
import org.scalatest.FunSuite

class RotateFilterTest extends FunSuite
{
    val img_0: Image = new Image(
        Vector(
            Vector(new Pixel(1), new Pixel(2), new Pixel(3)),
            Vector(new Pixel(4), new Pixel(5), new Pixel(6))
        )
    )
    val img_90: Image = new Image(
        Vector(
            Vector(new Pixel(4), new Pixel(1)),
            Vector(new Pixel(5), new Pixel(2)),
            Vector(new Pixel(6), new Pixel(3))
        )
    )
    val img_180: Image = new Image(
        Vector(
            Vector(new Pixel(6), new Pixel(5), new Pixel(4)),
            Vector(new Pixel(3), new Pixel(2), new Pixel(1))
        )
    )
    val img_270: Image = new Image(
        Vector(
            Vector(new Pixel(3), new Pixel(6)),
            Vector(new Pixel(2), new Pixel(5)),
            Vector(new Pixel(1), new Pixel(4))
        )
    )

    test("__rotate_valid_positive_deg__")
    {
        assert(new RotateFilter(0).applyTo(img_0) == img_0)
        assert(new RotateFilter(90).applyTo(img_0) == img_90)
        assert(new RotateFilter(180).applyTo(img_0) == img_180)
        assert(new RotateFilter(270).applyTo(img_0) == img_270)
        assert(new RotateFilter(360).applyTo(img_0) == img_0)
        assert(new RotateFilter(450).applyTo(img_0) == img_90)
        assert(new RotateFilter(540).applyTo(img_0) == img_180)
        assert(new RotateFilter(630).applyTo(img_0) == img_270)
        assert(new RotateFilter(720).applyTo(img_0) == img_0)
    }

    test("__rotate_valid_negative_deg__")
    {
        assert(new RotateFilter(-0).applyTo(img_0) == img_0)
        assert(new RotateFilter(-90).applyTo(img_0) == img_270)
        assert(new RotateFilter(-180).applyTo(img_0) == img_180)
        assert(new RotateFilter(-270).applyTo(img_0) == img_90)
        assert(new RotateFilter(-360).applyTo(img_0) == img_0)
        assert(new RotateFilter(-450).applyTo(img_0) == img_270)
        assert(new RotateFilter(-540).applyTo(img_0) == img_180)
        assert(new RotateFilter(-630).applyTo(img_0) == img_90)
        assert(new RotateFilter(-720).applyTo(img_0) == img_0)
    }

    test("__rotate_invalid__")
    {
        for(deg <- -1000 to 1000)
            if(deg % 90 != 0)
                assertThrows[IllegalArgumentException](new RotateFilter(deg))
    }
}
