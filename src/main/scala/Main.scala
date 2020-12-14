import model.{Image, AsciiGrid}
import parser.{InputParser, ConsoleInputParser}

object Main extends App
{
    println()
    println("=" * (25 * 2 + 18))
    println(s"${" " * 25}ASCIIArt generator${" " * 25}")
    println("=" * (25 * 2 + 18))

    try
    {
        /**
         * Input parser - can be replaced with other input parsers
         */
        val config: InputParser = ConsoleInputParser(args)

        // ---

        var img: Image = config.loader.load
        println(s">> Loaded given image")

        for(filter <- config.filters)
            img = filter.applyTo(img)
        println(s">> Applied ${config.filters.length} filter(s)")

        val ascii: AsciiGrid = config.converter.convert(img)
        println(s">> Converted to ASCII")

        for(renderer <- config.renderers)
            renderer.render(ascii)
        println(s">> Rendered result")
    }
    catch
    {
        case e: Exception =>
        {
            println(s">> !!! ERROR !!!")
            println(s">>\ttype: ${e.getClass.getSimpleName}")
            println(s">>\tmsg: ${e.getMessage}")
            println(s">>")
        }
    }
    finally
    {
        println(">> Exiting application...")
        println(">> Have a nice day :)")
        println()
    }
}
