package model

import org.scalatest.FunSuite

class PixelTest extends FunSuite
{
    test("__pixel_greyscale_valid__")
    {
        val px: Pixel = new Pixel(10)
        assert(px.greyscale == 10)
        assert(px.r.isEmpty)
        assert(px.g.isEmpty)
        assert(px.b.isEmpty)
    }

    test("__pixel_greyscale_invalid__")
    {
        assertThrows[IllegalArgumentException](new Pixel(-1))
        assertThrows[IllegalArgumentException](new Pixel(256))
    }

    test("__pixel_rgb_valid__")
    {
        var px: Pixel = new Pixel(1, 1, 1)
        assert(px.r.get == 1)
        assert(px.g.get == 1)
        assert(px.b.get == 1)
        assert(px.greyscale == 1) // 1.0

        px = new Pixel(123, 255, 10)
        assert(px.r.get == 123)
        assert(px.g.get == 255)
        assert(px.b.get == 10)
        assert(px.greyscale == 188) // 188.45
    }

    test("__pixel_rgb_invalid__")
    {
        assertThrows[IllegalArgumentException](new Pixel(-1, 1, 1))
        assertThrows[IllegalArgumentException](new Pixel(1, -1, 1))
        assertThrows[IllegalArgumentException](new Pixel(1, 1, -1))
        assertThrows[IllegalArgumentException](new Pixel(-1, -1, -1))
        assertThrows[IllegalArgumentException](new Pixel(256, 1, 1))
        assertThrows[IllegalArgumentException](new Pixel(1, 256, 1))
        assertThrows[IllegalArgumentException](new Pixel(1, 1, 256))
        assertThrows[IllegalArgumentException](new Pixel(256, 256, 256))
    }

    test("__pixel_equal__")
    {
        assert(new Pixel(0) == new Pixel(0))
        assert(new Pixel(0) != new Pixel(1))
        assert(new Pixel(1,1,1) == new Pixel(1,1,1))
        assert(new Pixel(1,1,1) != new Pixel(1,1,2))

        // same greyscale; different rgb
        val p1: Pixel = new Pixel(10,10,10)
        val p2: Pixel = new Pixel(30,0,10)
        assert(p1.greyscale == p2.greyscale)
        assert(p1 != p2)
    }
}
