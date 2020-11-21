package filter

import model.{Image, Pixel}
import org.scalatest.FunSuite

class InvertFilterTest extends FunSuite
{
    val invert: InvertFilter = new InvertFilter

    test("__invert_valid__")
    {
        val img: Image = new Image(
            Vector(
                Vector(new Pixel(1), new Pixel(2), new Pixel(3)),
                Vector(new Pixel(4), new Pixel(5), new Pixel(6)),
                Vector(new Pixel(7), new Pixel(8), new Pixel(9))
            )
        )
        val res: Image = new Image(
            Vector(
                Vector(new Pixel(254), new Pixel(253), new Pixel(252)),
                Vector(new Pixel(251), new Pixel(250), new Pixel(249)),
                Vector(new Pixel(248), new Pixel(247), new Pixel(246))
            )
        )

        assert(invert.applyTo(img) == res)
        assert(invert.applyTo(invert.applyTo(img)) == img)
    }

    test("__invert_min_max__")
    {
        val img: Image = new Image(
            Vector(
                Vector(new Pixel(0), new Pixel(0), new Pixel(0)),
                Vector(new Pixel(0), new Pixel(0), new Pixel(0)),
                Vector(new Pixel(0), new Pixel(0), new Pixel(0))
            )
        )
        val res: Image = new Image(
            Vector(
                Vector(new Pixel(255), new Pixel(255), new Pixel(255)),
                Vector(new Pixel(255), new Pixel(255), new Pixel(255)),
                Vector(new Pixel(255), new Pixel(255), new Pixel(255))
            )
        )

        assert(invert.applyTo(img) == res)
        assert(invert.applyTo(invert.applyTo(img)) == img)
    }
}
