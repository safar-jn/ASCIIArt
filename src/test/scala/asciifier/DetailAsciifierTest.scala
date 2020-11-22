package asciifier

import model._
import org.scalatest.FunSuite

class DetailAsciifierTest extends FunSuite
{
    val converter: DetailAsciifier = new DetailAsciifier

    test("__detail_ascii_converter_pixel_transform_min_max__")
    {
        assert(converter.pixelTransform(Pixel(0)) == converter.charset.head)
        assert(converter.pixelTransform(Pixel(255)) == converter.charset.last)
    }

    test("__detail_ascii_converter_pixel_transform__")
    {
        // check that all chars from set are used
        var s: String = ""

        for(i <- 0 until 255)
            s += converter.pixelTransform(Pixel(i))

        assert(s.toSeq.distinct.length == converter.charset.length)

        // check that groups are evenly spread -> all are used ((255/_set.length) +- 1) times
        var cnt: Set[Int] = Set.empty

        for(x <- converter.charset)
            cnt = cnt.incl(s.count(c => c == x))

        for(i <- cnt)
            assert(i <= ((255 / converter.charset.length) + 1) && i >= ((255 / converter.charset.length) - 1) )
    }

    test("__detail_ascii_converter_convert__")
    {
        val img: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(0), Pixel(4), Pixel(8)),   // groups repeat in pattern: 4x 4x 3x
                    Vector(Pixel(11), Pixel(15), Pixel(19)),
                    Vector(Pixel(22), Pixel(26), Pixel(255))
                )
            )
        )
        val res: AsciiGrid = AsciiGrid(
            Vector(
                Vector(converter.charset.head, converter.charset(1), converter.charset(2)),
                Vector(converter.charset(3), converter.charset(4), converter.charset(5)),
                Vector(converter.charset(6), converter.charset(7), converter.charset.last)
            )
        )

        assert(converter.convert(img) == res)
    }
}
