package model

import org.scalatest.FunSuite

class PixelTest extends FunSuite
{
    test("__Pixel_greyscale_valid__")
    {
        val px: Pixel = Pixel(10)
        assert(px.greyscale == 10)
        assert(px.r.isEmpty)
        assert(px.g.isEmpty)
        assert(px.b.isEmpty)
    }

    test("__Pixel_greyscale_invalid__")
    {
        assertThrows[IllegalArgumentException](Pixel(-1))
        assertThrows[IllegalArgumentException](Pixel(256))
    }

    test("__Pixel_rgb_valid__")
    {
        var px: Pixel = Pixel(1, 1, 1)
        assert(px.r.get == 1)
        assert(px.g.get == 1)
        assert(px.b.get == 1)
        assert(px.greyscale == 1) // 1.0

        px = Pixel(123, 255, 10)
        assert(px.r.get == 123)
        assert(px.g.get == 255)
        assert(px.b.get == 10)
        assert(px.greyscale == 188) // 188.45
    }

    test("__Pixel_rgb_invalid__")
    {
        assertThrows[IllegalArgumentException](Pixel(-1, 1, 1))
        assertThrows[IllegalArgumentException](Pixel(1, -1, 1))
        assertThrows[IllegalArgumentException](Pixel(1, 1, -1))
        assertThrows[IllegalArgumentException](Pixel(-1, -1, -1))
        assertThrows[IllegalArgumentException](Pixel(256, 1, 1))
        assertThrows[IllegalArgumentException](Pixel(1, 256, 1))
        assertThrows[IllegalArgumentException](Pixel(1, 1, 256))
        assertThrows[IllegalArgumentException](Pixel(256, 256, 256))
    }

    test("__Pixel_equality__")
    {
        assert(Pixel(0) == Pixel(0))
        assert(Pixel(0) != Pixel(1))
        assert(Pixel(1,1,1) == Pixel(1,1,1))
        assert(Pixel(1,1,1) != Pixel(1,1,2))
    }

    test("__Pixel_equality_same_greyscale_different_RGB__")
    {
        val p1: Pixel = Pixel(10,10,10)
        val p2: Pixel = Pixel(30,0,10)
        assert(p1.greyscale == p2.greyscale)
        assert(p1 != p2)
    }

    test("__Pixel_unapply__")
    {
        var px: Pixel = Pixel(1)
        assert(Pixel.unapply(px).get == (None, None, None, 1))

        px = Pixel(1, 1, 1)
        assert(Pixel.unapply(px).get == (Some(1), Some(1), Some(1), 1))
    }
}
