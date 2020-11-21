import model.Image
import parser.{ConsoleInputParser, InputParser}

object Main extends App
{
    /**
     * Input parser - can be replaced with other input parsers
     */
    val config: InputParser = ConsoleInputParser.setup(args)

    // ---

    var img: Image = config.loader.load

    for(filter <- config.filters)
        img = filter.applyTo(img)

    val ascii: Vector[Vector[Char]] = config.converter.convert(img)

    for(renderer <- config.renderers)
        renderer.render(ascii)
}
