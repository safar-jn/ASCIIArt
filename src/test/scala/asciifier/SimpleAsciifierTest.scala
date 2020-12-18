package asciifier

import model._
import org.scalatest.FunSuite

class SimpleAsciifierTest extends FunSuite
{
    val converter: SimpleAsciifier = new SimpleAsciifier
    val charset: List[Char] = """@%#*+=-:. """.toList

    test("__SimpleAsciifier_pixelTransform_min_max__")
    {
        assert(converter.pixelTransform(Pixel(0)) == charset.head)
        assert(converter.pixelTransform(Pixel(255)) == charset.last)
    }

    test("__SimpleAsciifier_pixelTransform_usage_of_all_chars__")
    {
        // check that all chars from set are used
        var s: String = ""

        for(i <- 0 until 255)
            s += converter.pixelTransform(Pixel(i))

        assert(s.toSeq.distinct.length == charset.length)
    }

    test("__SimpleAsciifier_pixelTransform_even_distribution_of_all_chars__")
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

    test("__SimpleAsciifier_convert__")
    {
        val img: Image = Image(
            PixelGrid(
                Vector(
                    Vector(Pixel(0), Pixel(26), Pixel(52)),     // groups repeat in pattern: 26x 26x 25x
                    Vector(Pixel(77), Pixel(103), Pixel(129)),
                    Vector(Pixel(154), Pixel(180), Pixel(255))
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