package model

import org.scalatest.FunSuite

class PixelGridTest extends FunSuite
{
    val grid: Vector[Vector[Pixel]] = Vector(Vector(Pixel(1), Pixel(2))) // 1x2 -> 1 2

    test("__pixel_grid_valid_landscape__")
    {
        val pxGrid: PixelGrid = PixelGrid(grid)

        assert(pxGrid.height == 1)
        assert(pxGrid.width == 2)

        var i: Int = 1
        for(y <- 0 until pxGrid.height; x <- 0 until pxGrid.width)
        {
            assert(pxGrid(y,x) == Pixel(i))
            i += 1
        }
    }

    test("__pixel_grid_valid_square__")
    {
        val pxGrid: PixelGrid = PixelGrid(grid :+ Vector(Pixel(3), Pixel(4)))

        assert(pxGrid.height == 2)
        assert(pxGrid.width == 2)

        var i: Int = 1
        for(y <- 0 until pxGrid.height; x <- 0 until pxGrid.width)
        {
            assert(pxGrid(y,x) == Pixel(i))
            i += 1
        }
    }

    test("__pixel_grid_valid_portrait__")
    {
        val pxGrid: PixelGrid = PixelGrid(grid ++ Vector(
            Vector(Pixel(3), Pixel(4)),
            Vector(Pixel(5), Pixel(6))
        ))

        assert(pxGrid.height == 3)
        assert(pxGrid.width == 2)

        var i: Int = 1
        for(y <- 0 until pxGrid.height; x <- 0 until pxGrid.width)
        {
            assert(pxGrid(y,x) == Pixel(i))
            i += 1
        }
    }

    test("__ascii_grid_apply__")
    {
        val pxGrid: PixelGrid = PixelGrid(grid :+ Vector(Pixel(3), Pixel(4)))
        assert(pxGrid(0, 0) == Pixel(1))
        assert(pxGrid(0, 1) == Pixel(2))
        assert(pxGrid(1, 0) == Pixel(3))
        assert(pxGrid(1, 1) == Pixel(4))
    }

    test("__pixel_grid_invalid__")
    {
        assertThrows[IllegalArgumentException](PixelGrid(Vector.empty))
        assertThrows[IllegalArgumentException](PixelGrid(Vector(Vector.empty)))
        assertThrows[IllegalArgumentException](
            PixelGrid(
                Vector(
                    Vector(Pixel(1)),
                    Vector(Pixel(2), Pixel(3))
                )
            )
        )
    }

    test("__pixel_grid_equality__")
    {
        val px1: PixelGrid = PixelGrid(grid)
        var px2: PixelGrid = PixelGrid(grid)
        assert(px1 == px2)

        px2 = PixelGrid(grid :+ Vector(Pixel(0), Pixel(0)))
        assert(px1 != px2)

        px2 = PixelGrid(Vector(grid(0).reverse))
        assert(px1 != px2)
    }

    test("__pixel_grid_unapply__")
    {
        val pxGrid: PixelGrid = PixelGrid(grid)
        assert(PixelGrid.unapply(pxGrid).get == grid)
    }
}
