package model

import org.scalatest.FunSuite

class ImageTest extends FunSuite
{
    val pixelGrid: Vector[Vector[Pixel]] = Vector(
        Vector(new Pixel(1), new Pixel(2), new Pixel(3)),
        Vector(new Pixel(4), new Pixel(5), new Pixel(6))
    )

    test("__image_valid_landscape_")
    {
        val img: Image = new Image(pixelGrid)

        assert(img.height == 2)
        assert(img.width == 3)

        var i: Int = 1
        for(y <- 0 until img.height; x <- 0 until img.width)
        {
            assert(img.getPixel(y, x) == new Pixel(i))
            i += 1
        }
    }

    test("__image_valid_square__")
    {
        val img: Image = new Image(
            pixelGrid :+ Vector(new Pixel(7), new Pixel(8), new Pixel(9))
        )

        assert(img.height == 3)
        assert(img.width == 3)

        var i: Int = 1
        for(y <- 0 until img.height; x <- 0 until img.width)
        {
            assert(img.getPixel(y, x) == new Pixel(i))
            i += 1
        }
    }

    test("__image_valid_portrait__")
    {
        val img: Image = new Image(
            pixelGrid ++ Vector(
                Vector(new Pixel(7), new Pixel(8), new Pixel(9)),
                Vector(new Pixel(10), new Pixel(11), new Pixel(12))
            )
        )

        assert(img.height == 4)
        assert(img.width == 3)

        var i: Int = 1
        for(y <- 0 until img.height; x <- 0 until img.width)
        {
            assert(img.getPixel(y, x) == new Pixel(i))
            i += 1
        }
    }

    test("__image_invalid__")
    {
        assertThrows[IllegalArgumentException](new Image(Vector.empty))
        assertThrows[IllegalArgumentException](new Image(Vector(Vector.empty)))
    }

    test("__image_equal__")
    {
        val i1: Image = new Image(pixelGrid)
        var i2: Image = new Image(pixelGrid)
        assert(i1 == i2)

        i2 = new Image(pixelGrid :+ Vector(new Pixel(0), new Pixel(0), new Pixel(0)))
        assert(i1 != i2)

        i2 = new Image(pixelGrid.reverse)
        assert(i1 != i2)
    }
}
