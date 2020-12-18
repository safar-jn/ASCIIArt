package filter

import model.{Image, Pixel, PixelGrid}
import org.scalatest.FunSuite

class FlipFilterTest extends FunSuite
{
    val imgEven: Image = Image(
        PixelGrid(
            Vector(
                Vector(Pixel(1), Pixel(2)),
                Vector(Pixel(3), Pixel(4))
            )
        )
    )
    val imgOdd: Image = Image(
        PixelGrid(
            Vector(
                Vector(Pixel(1), Pixel(2), Pixel(3)),
                Vector(Pixel(4), Pixel(5), Pixel(6)),
                Vector(Pixel(7), Pixel(8), Pixel(9))
            )
        )
    )
    val flipX: FlipFilter = new FlipFilter('x')
    val flipY: FlipFilter = new FlipFilter('y')

    test("__FlipFilter_flip_valid_min__")
    {
        val i1: Image = Image(
            PixelGrid(
                Vector(Vector(Pixel(1)))
            )
        )
        val i2: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(1), Pixel(2), Pixel(3))
                )
            )
        )
        val i3: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(1)),
                    Vector(Pixel(2)),
                    Vector(Pixel(3))
                )
            )
        )

        assert(flipX.applyTo(i1) == i1)
        assert(flipY.applyTo(i1) == i1)
        assert(flipX.applyTo(i2) == i2)
        assert(flipY.applyTo(i3) == i3)
    }

    test("__FlipFilter_flip_valid_x_even__")
    {
        val filtered: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(3), Pixel(4)),
                    Vector(Pixel(1), Pixel(2))
                )
            )
        )

        assert(flipX.applyTo(imgEven) == filtered)
        assert(flipX.applyTo(flipX.applyTo(imgEven)) == imgEven)
    }

    test("__FlipFilter_flip_valid_x_odd__")
    {
        val filtered: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(7), Pixel(8), Pixel(9)),
                    Vector(Pixel(4), Pixel(5), Pixel(6)),
                    Vector(Pixel(1), Pixel(2), Pixel(3))
                )
            )
        )

        assert(flipX.applyTo(imgOdd) == filtered)
        assert(flipX.applyTo(flipX.applyTo(imgOdd)) == imgOdd)
    }

    test("__FlipFilter_flip_valid_y_even__")
    {
        val filtered: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(2), Pixel(1)),
                    Vector(Pixel(4), Pixel(3))
                )
            )
        )

        assert(flipY.applyTo(imgEven) == filtered)
        assert(flipY.applyTo(flipY.applyTo(imgEven)) == imgEven)
    }

    test("__FlipFilter_flip_valid_y_odd__")
    {
        val filtered: Image = Image(
            PixelGrid(
                Vector(
                    Vector( Pixel(3), Pixel(2),Pixel(1)),
                    Vector( Pixel(6), Pixel(5),Pixel(4)),
                    Vector( Pixel(9), Pixel(8),Pixel(7))
                )
            )
        )

        assert(flipY.applyTo(imgOdd) == filtered)
        assert(flipY.applyTo(flipY.applyTo(imgOdd)) == imgOdd)
    }

    test("__FlipFilter_flip_valid_xy__")
    {
        val filtered: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(4), Pixel(3)),
                    Vector(Pixel(2), Pixel(1))
                )
            )
        )

        assert(flipX.applyTo(flipY.applyTo(imgEven)) == filtered)
        assert(flipY.applyTo(flipX.applyTo(imgEven)) == filtered)
        assert(flipX.applyTo(flipY.applyTo(flipY.applyTo(flipX.applyTo(imgEven)))) == imgEven)
        assert(flipY.applyTo(flipX.applyTo(flipX.applyTo(flipY.applyTo(imgEven)))) == imgEven)
    }

    test("__FlipFilter_flip_invalid__")
    {
        assertThrows[IllegalArgumentException](new FlipFilter('a'))
        assertThrows[IllegalArgumentException](new FlipFilter('z'))
        assertThrows[IllegalArgumentException](new FlipFilter('!'))
        assertThrows[IllegalArgumentException](new FlipFilter('0'))
        assertThrows[IllegalArgumentException](new FlipFilter('1'))
    }
}
