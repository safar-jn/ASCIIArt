package filter

import model.{Image, Pixel}
import org.scalatest.FunSuite

class FlipFilterTest extends FunSuite
{
    val imgEven: Image = new Image(
        Vector(
            Vector(new Pixel(1), new Pixel(2)),
            Vector(new Pixel(3), new Pixel(4))
        )
    )
    val imgOdd: Image = new Image(
        Vector(
            Vector(new Pixel(1), new Pixel(2), new Pixel(3)),
            Vector(new Pixel(4), new Pixel(5), new Pixel(6)),
            Vector(new Pixel(7), new Pixel(8), new Pixel(9))
        )
    )
    val flipX: FlipFilter = new FlipFilter('x')
    val flipY: FlipFilter = new FlipFilter('y')

    test("__flip_valid_x_even__")
    {
        val res: Image = new Image(
            Vector(
                Vector(new Pixel(3), new Pixel(4)),
                Vector(new Pixel(1), new Pixel(2))
            )
        )

        assert(flipX.applyTo(imgEven) == res)
        assert(flipX.applyTo(flipX.applyTo(imgEven)) == imgEven)
    }

    test("__flip_valid_x_odd__")
    {
        val res: Image = new Image(
            Vector(
                Vector(new Pixel(7), new Pixel(8), new Pixel(9)),
                Vector(new Pixel(4), new Pixel(5), new Pixel(6)),
                Vector(new Pixel(1), new Pixel(2), new Pixel(3))
            )
        )

        assert(flipX.applyTo(imgOdd) == res)
        assert(flipX.applyTo(flipX.applyTo(imgOdd)) == imgOdd)
    }

    test("__flip_valid_y_even__")
    {
        val res: Image = new Image(
            Vector(
                Vector(new Pixel(2), new Pixel(1)),
                Vector(new Pixel(4), new Pixel(3))
            )
        )

        assert(flipY.applyTo(imgEven) == res)
        assert(flipY.applyTo(flipY.applyTo(imgEven)) == imgEven)
    }

    test("__flip_valid_y_odd__")
    {
        val res: Image = new Image(
            Vector(
                Vector( new Pixel(3), new Pixel(2),new Pixel(1)),
                Vector( new Pixel(6), new Pixel(5),new Pixel(4)),
                Vector( new Pixel(9), new Pixel(8),new Pixel(7))
            )
        )

        assert(flipY.applyTo(imgOdd) == res)
        assert(flipY.applyTo(flipY.applyTo(imgOdd)) == imgOdd)
    }

    test("__flip_valid_xy__")
    {
        val res: Image = new Image(
            Vector(
                Vector(new Pixel(4), new Pixel(3)),
                Vector(new Pixel(2), new Pixel(1))
            )
        )

        assert(flipX.applyTo(flipY.applyTo(imgEven)) == res)
        assert(flipY.applyTo(flipX.applyTo(imgEven)) == res)
        assert(flipX.applyTo(flipY.applyTo(flipY.applyTo(flipX.applyTo(imgEven)))) == imgEven)
        assert(flipY.applyTo(flipX.applyTo(flipX.applyTo(flipY.applyTo(imgEven)))) == imgEven)
    }

    test("__flip_invalid__")
    {
        assertThrows[IllegalArgumentException](new FlipFilter('a'))
        assertThrows[IllegalArgumentException](new FlipFilter('z'))
        assertThrows[IllegalArgumentException](new FlipFilter('!'))
    }
}
