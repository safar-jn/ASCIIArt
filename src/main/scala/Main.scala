import loader.file.FileDoesNotExistException
import model._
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

        var img: Image = config.loader.load

        for(filter <- config.filters)
            img = filter.applyTo(img)

        val ascii: AsciiGrid = config.converter.convert(img)

        for(renderer <- config.renderers)
            renderer.render(ascii)

        println(s">> Successfully loaded image, applied ${config.filters.length} filters and converted to ASCII")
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
