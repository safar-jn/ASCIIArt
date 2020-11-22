import loader.file.FileDoesNotExistException
import model.{AsciiGrid, Image}
import parser._

object Main extends App
{
    try
    {
        /**
         * Input parser - can be replaced with other input parsers
         */
        val config: InputParser = ConsoleInputParser(args)

        // ---

        println(">> Successfully parsed input")

        var img: Image = config.loader.load

        println(">> Successfully loaded image")

        for(filter <- config.filters)
            img = filter.applyTo(img)

        println(">> Successfully applied filters")

        val ascii: AsciiGrid = config.converter.convert(img)

        println(">> Successfully converted to ASCII")

        for(renderer <- config.renderers)
            renderer.render(ascii)

        println(">> Successfully rendered ascii")
    }
    catch
    {
        case e: UnknownArgumentException => println(s">> UnknownArgument: ${e.getMessage}")
        case e: InvalidArgumentValueException => println(s">> InvalidArgumentValue: ${e.getMessage}")
        case e: MissingMandatoryArgumentException => println(s">> MissingArgument: ${e.getMessage}")
        case e: FileDoesNotExistException => println(s">> FileDoesNotExist: ${e.getMessage}")
    }
    finally
    {
        println(">> Exiting application...")
        println(">> Have a nice day :)")
    }
}
