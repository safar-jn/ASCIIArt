package model

import org.scalatest.FunSuite

class ImageTest extends FunSuite
{
    val grid: Vector[Vector[Pixel]] = Vector(
        Vector(Pixel(1), Pixel(2), Pixel(3)),
        Vector(Pixel(4), Pixel(5), Pixel(6))
    )

    test("__image_valid_landscape_")
    {
        val img: Image = Image(PixelGrid(grid))

        assert(img.height == 2)
        assert(img.width == 3)

        var i: Int = 1
        for(y <- 0 until img.height; x <- 0 until img.width)
        {
            assert(img.getPixel(y, x) == Pixel(i))
            i += 1
        }
    }

    test("__image_valid_square__")
    {
        val img: Image = Image(PixelGrid(grid :+ Vector(Pixel(7), Pixel(8), Pixel(9))))

        assert(img.height == 3)
        assert(img.width == 3)

        var i: Int = 1
        for(y <- 0 until img.height; x <- 0 until img.width)
        {
            assert(img.getPixel(y, x) == Pixel(i))
            i += 1
        }
    }

    test("__image_valid_portrait__")
    {
        val img: Image = Image(
            PixelGrid(
                grid ++ Vector(
                    Vector(Pixel(7), Pixel(8), Pixel(9)),
                    Vector(Pixel(10), Pixel(11), Pixel(12))
                )
            )
        )

        assert(img.height == 4)
        assert(img.width == 3)

        var i: Int = 1
        for(y <- 0 until img.height; x <- 0 until img.width)
        {
            assert(img.getPixel(y, x) == Pixel(i))
            i += 1
        }
    }

    test("__image_equality__")
    {
        val i1: Image = Image(PixelGrid(grid))
        var i2: Image = Image(PixelGrid(grid))
        assert(i1 == i2)

        i2 = Image(PixelGrid(grid :+ Vector(Pixel(0), Pixel(0), Pixel(0))))
        assert(i1 != i2)

        i2 = Image(PixelGrid(grid.reverse))
        assert(i1 != i2)
    }
}
