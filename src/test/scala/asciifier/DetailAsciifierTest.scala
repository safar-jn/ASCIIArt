package asciifier

import model._
import org.scalatest.FunSuite

class DetailAsciifierTest extends FunSuite
{
    val converter: DetailAsciifier = new DetailAsciifier
    val charset: List[Char] = """$@B%8&WM#*oahkbdpqwmZO0QLCJUYXzcvunxrjft/\|()1{}[]?-_+~<>i!lI;:,"^`'. """.toList

    test("__DetailAsciifier_pixelTransform_min_max__")
    {
        assert(converter.pixelTransform(Pixel(0)) == charset.head)
        assert(converter.pixelTransform(Pixel(255)) == charset.last)
    }

    test("__DetailAsciifier_pixelTransform_usage_of_all_chars__")
    {
        // check that all chars from set are used
        var s: String = ""

        for(i <- 0 until 255)
            s += converter.pixelTransform(Pixel(i))

        assert(s.toSeq.distinct.length == charset.length)
    }

    test("__DetailAsciifier_pixelTransform_even_distribution_of_all_chars__")
    {
        // check that groups are evenly spread -> all are used ((255/_set.length) +- 1) times
        var s: String = ""
        var cnt: Set[Int] = Set.empty

        for(i <- 0 until 255)
            s += converter.pixelTransform(Pixel(i))

        for(x <- charset)
            cnt = cnt.incl(s.count(c => c == x))

        for(i <- cnt)
            assert(i <= ((255 / charset.length) + 1) && i >= ((255 / charset.length) - 1) )
    }

    test("__DetailAsciifier_convert__")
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
                Vector(charset.head, charset(1), charset(2)),
                Vector(charset(3), charset(4), charset(5)),
                Vector(charset(6), charset(7), charset.last)
            )
        )

        assert(converter.convert(img) == res)
    }
}
