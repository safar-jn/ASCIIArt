package converter

import model.{Image, Pixel}
import org.scalatest.FunSuite

class SimpleAsciiConverterTest extends FunSuite
{
    val converter: SimpleAsciiConverter = new SimpleAsciiConverter

    test("__simple_ascii_converter_pixel_transform_min_max__")
    {
        assert(converter.pixelTransform(new Pixel(0)) == converter._set.head)
        assert(converter.pixelTransform(new Pixel(255)) == converter._set.last)
    }

    test("__simple_ascii_converter_pixel_transform__")
    {
        // check that all chars from set are used
        var s: String = ""

        for(i <- 0 until 255)
            s += converter.pixelTransform(new Pixel(i))

        assert(s.toSeq.distinct.length == converter._set.length)

        // check that groups are evenly spread -> all are used ((255/_set.length) +- 1) times
        var cnt: Set[Int] = Set.empty

        for(x <- converter._set)
            cnt = cnt.incl(s.count(c => c == x))

        for(i <- cnt)
            assert(i <= ((255 / converter._set.length) + 1) && i >= ((255 / converter._set.length) - 1) )
    }

    test("__simple_ascii_converter_convert__")
    {
        val img: Image = new Image(
            Vector(
                Vector(new Pixel(0), new Pixel(26), new Pixel(52)),     // groups repeat in pattern: 26x 26x 25x
                Vector(new Pixel(77), new Pixel(103), new Pixel(129)),
                Vector(new Pixel(154), new Pixel(180), new Pixel(255))
            )
        )
        val res: Vector[Vector[Char]] = Vector(
            Vector(converter._set.head, converter._set(1), converter._set(2)),
            Vector(converter._set(3), converter._set(4), converter._set(5)),
            Vector(converter._set(6), converter._set(7), converter._set.last)
        )

        assert(converter.convert(img) == res)
    }
}