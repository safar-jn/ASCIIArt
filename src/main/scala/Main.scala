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
        val config: InputParser = ConsoleInputParser.setup(args)

        // ---

        var img: Image = config.loader.load

        for(filter <- config.filters)
            img = filter.applyTo(img)

        val ascii: AsciiGrid = config.converter.convert(img)

        for(renderer <- config.renderers)
            renderer.render(ascii)
    }
    catch
    {
        case e: UnknownArgumentException => false
        case e: InvalidArgumentValueException => false
        case e: MissingMandatoryArgumentException => false
        case e: FileDoesNotExistException => false
        case e: IllegalArgumentException => false
    }
    finally
    {
        println(">> exiting application...")
        println(">> have a nice day :)")
    }
}
