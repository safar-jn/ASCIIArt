package model

import org.scalatest.FunSuite

class AsciiGridTest extends FunSuite
{
    val grid: Vector[Vector[Char]] = Vector(Vector('a', 'b')) // 1x2 -> a b

    test("__ascii_grid_valid_landscape__")
    {
        val asciiGrid: AsciiGrid = AsciiGrid(grid)

        assert(asciiGrid.height == 1)
        assert(asciiGrid.width == 2)

        var i: Int = 'a'.toInt
        for(y <- 0 until asciiGrid.height; x <- 0 until asciiGrid.width)
        {
            assert(asciiGrid(y,x) == i.toChar)
            i += 1
        }
    }

    test("__ascii_grid_valid_square__")
    {
        val asciiGrid: AsciiGrid = AsciiGrid(grid :+ Vector('c', 'd'))

        assert(asciiGrid.height == 2)
        assert(asciiGrid.width == 2)

        var i: Int = 'a'.toInt
        for(y <- 0 until asciiGrid.height; x <- 0 until asciiGrid.width)
        {
            assert(asciiGrid(y,x) == i.toChar)
            i += 1
        }
    }

    test("__ascii_grid_valid_portrait__")
    {
        val asciiGrid: AsciiGrid = AsciiGrid(grid ++ Vector(
            Vector('c', 'd'),
            Vector('e', 'f')
        ))

        assert(asciiGrid.height == 3)
        assert(asciiGrid.width == 2)

        var i: Int = 'a'.toInt
        for(y <- 0 until asciiGrid.height; x <- 0 until asciiGrid.width)
        {
            assert(asciiGrid(y,x) == i.toChar)
            i += 1
        }
    }

    test("__ascii_grid_apply__")
    {
        val asciiGrid: AsciiGrid = AsciiGrid(grid :+ Vector('c', 'd'))
        assert(asciiGrid(0, 0) == 'a')
        assert(asciiGrid(0, 1) == 'b')
        assert(asciiGrid(1, 0) == 'c')
        assert(asciiGrid(1, 1) == 'd')
    }

    test("__ascii_grid_invalid__")
    {
        assertThrows[IllegalArgumentException](AsciiGrid(Vector.empty))
        assertThrows[IllegalArgumentException](AsciiGrid(Vector(Vector.empty)))
        assertThrows[IllegalArgumentException](
            AsciiGrid(
                Vector(
                    Vector('a'),
                    Vector('b', 'c')
                )
            )
        )
    }

    test("__ascii_grid_equality__")
    {
        val as1: AsciiGrid = AsciiGrid(grid)
        var as2: AsciiGrid = AsciiGrid(grid)
        assert(as1 == as2)

        as2 = AsciiGrid(grid :+ Vector('c', 'd'))
        assert(as1 != as2)

        as2 = AsciiGrid(Vector(grid(0).reverse))
        assert(as1 != as2)
    }
    
    test("__ascii_grid_unapply__")
    {
        val asciiGrid: AsciiGrid = AsciiGrid(grid)
        assert(AsciiGrid.unapply(asciiGrid).get == grid)
    }
}
