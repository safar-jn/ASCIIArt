package filter

import model.{Image, Pixel, PixelGrid}
import org.scalatest.FunSuite

class InvertFilterTest extends FunSuite
{
    val invert: InvertFilter = new InvertFilter

    test("__InvertFilter_invert_valid__")
    {
        val img: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(1), Pixel(2), Pixel(3)),
                    Vector(Pixel(4), Pixel(5), Pixel(6)),
                    Vector(Pixel(7), Pixel(8), Pixel(9))
                )
            )
        )
        val filtered: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(254), Pixel(253), Pixel(252)),
                    Vector(Pixel(251), Pixel(250), Pixel(249)),
                    Vector(Pixel(248), Pixel(247), Pixel(246))
                )
            )
        )

        assert(invert.applyTo(img) == filtered)
        assert(invert.applyTo(invert.applyTo(img)) == img)
    }

    test("__InvertFilter_invert_min_max__")
    {
        val img: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(0), Pixel(0), Pixel(0)),
                    Vector(Pixel(0), Pixel(0), Pixel(0)),
                    Vector(Pixel(0), Pixel(0), Pixel(0))
                )
            )
        )
        val filtered: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(255), Pixel(255), Pixel(255)),
                    Vector(Pixel(255), Pixel(255), Pixel(255)),
                    Vector(Pixel(255), Pixel(255), Pixel(255))
                )
            )
        )

        assert(invert.applyTo(img) == filtered)
        assert(invert.applyTo(invert.applyTo(img)) == img)
    }
}
