package model

import org.scalatest.FunSuite

/**
 * Testing Grid trait defaults
 */
class GridTest extends FunSuite
{
    case class MockGrid(grid: Vector[Vector[Any]]) extends Grid

    test("__Grid_defaults__")
    {
        val grid: MockGrid = MockGrid(Vector(Vector(1, 2)))
        assert(grid.height == 1)
        assert(grid.width == 2)
        assert(grid(0, 0) == 1)
        assert(grid(0, 1) == 2)
    }

    test("__Grid_invalid__")
    {
        assertThrows[IllegalArgumentException](MockGrid(Vector.empty))
        assertThrows[IllegalArgumentException](MockGrid(Vector(Vector.empty)))
        assertThrows[IllegalArgumentException](
            MockGrid(
                Vector(
                    Vector('a'),
                    Vector('b', 'c')
                )
            )
        )
    }
}
