package filter

import model.{Image, Pixel, PixelGrid}
import org.scalatest.FunSuite

class RotateFilterTest extends FunSuite
{
    val img_0: Image = Image(
        PixelGrid(
            Vector(
                Vector(Pixel(1), Pixel(2), Pixel(3)),
                Vector(Pixel(4), Pixel(5), Pixel(6))
            )
        )
    )
    val img_90: Image = Image(
        PixelGrid(
            Vector(
                Vector(Pixel(4), Pixel(1)),
                Vector(Pixel(5), Pixel(2)),
                Vector(Pixel(6), Pixel(3))
            )
        )
    )
    val img_180: Image = Image(
        PixelGrid(
            Vector(
                Vector(Pixel(6), Pixel(5), Pixel(4)),
                Vector(Pixel(3), Pixel(2), Pixel(1))
            )
        )
    )
    val img_270: Image = Image(
        PixelGrid(
            Vector(
                Vector(Pixel(3), Pixel(6)),
                Vector(Pixel(2), Pixel(5)),
                Vector(Pixel(1), Pixel(4))
            )
        )
    )
    
    test("__RotateFilter_rotate_valid_min__")
    {
        val img: Image = Image(PixelGrid(Vector(Vector(Pixel(1)))))
        assert(new RotateFilter(0).applyTo(img) == img)
        assert(new RotateFilter(90).applyTo(img) == img)
        assert(new RotateFilter(180).applyTo(img) == img)
        assert(new RotateFilter(270).applyTo(img) == img)
        assert(new RotateFilter(360).applyTo(img) == img)
    }

    test("__RotateFilter_rotate_valid_positive_deg__")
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

    test("__RotateFilter_rotate_valid_negative_deg__")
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

    test("__RotateFilter_rotate_invalid__")
    {
        for(deg <- -1000 to 1000)
            if(deg % 90 != 0)
                assertThrows[IllegalArgumentException](new RotateFilter(deg))
    }
}
