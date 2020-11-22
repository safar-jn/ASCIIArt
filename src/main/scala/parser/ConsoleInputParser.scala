package parser

import filter.{BrightnessFilter, Filter, FlipFilter, InvertFilter, RotateFilter, ScaleFilter}
import loader.ImageLoader
import loader.file.{GifFileLoader, JpgFileLoader, PngFileLoader}
import renderer.{ConsoleRenderer, FileRenderer, OutputRenderer}
import scala.collection.mutable.ListBuffer

/**
 * Extension for parsing input in form of console arguments
 */
class ConsoleInputParser extends InputParser
{
    /**
     * Parses individual console arguments and based on that sets the option variables defined in InputParser
     *
     * @param name name of the console argument
     * @param value value of the console argument
     */
    def parseArg(name: String, value: Option[String]=None): Unit = name match
    {
        case "--image" =>
        {
            if(!validate(value, """^(?:(?:(?:\w:)?(?:\\|\/)?)|(?:\\\\))?(?:[^\\\/:<>|*?"]+(?:\\|\/)?)*$"""))
                throw new InvalidArgumentValueException(s"'$name <path>' : invalid path -> $value")

            value.get match
            {
                case x if x.endsWith(".jpg") || x.endsWith(".jpeg") => this._loader = Some(new JpgFileLoader(value.get))
                case x if x.endsWith(".png") => this._loader = Some(new PngFileLoader(value.get))
                case x if x.endsWith(".gif") => this._loader = Some(new GifFileLoader(value.get))
                case _ => throw new InvalidArgumentValueException(s"'$name <path>' : unsupported file type -> $value")
            }
        }
        case "--rotate" =>
        {
            if(!validate(value, """(\+|-)?[\d]+"""))
                throw new InvalidArgumentValueException(s"'$name <degrees>' : invalid degrees -> $value")

            this._filters += new RotateFilter(value.get.toInt)
        }
        case "--scale" =>
        {
            if(!validate(value, """\d*.?\d+"""))
                throw new InvalidArgumentValueException(s"'$name <scale>' : invalid scale -> $value")

            this._filters += new ScaleFilter(value.get.toDouble)
        }
        case "--invert" =>
        {
            if(value.isDefined)
                throw new InvalidArgumentValueException(s"$name can't have a value")

            this._filters += new InvertFilter
        }
        case "--flip" =>
        {
            if(!validate(value, """(?i)[xy]"""))
                throw new InvalidArgumentValueException(s"'$name <axis>' : invalid axis -> $value")

            this._filters += new FlipFilter(value.get(0))
        }
        case "--brightness" =>
        {
            if(!validate(value, """(\+|-)?[\d]+"""))
                throw new InvalidArgumentValueException(s"'$name <brightness>' : invalid brightness -> $value")

            this._filters += new BrightnessFilter(value.get.toInt)
        }
        case "--output-console" =>
        {
            if(value.isDefined)
                throw new InvalidArgumentValueException(s"$name can't have a value")

            this._renderers += new ConsoleRenderer
        }
        case "--output-file" =>
        {
            if(!validate(value, """^(?:(?:(?:\w:)?(?:\\|\/)?)|(?:\\\\))?(?:[^\\\/:<>|*?"]+(?:\\|\/)?)*$"""))
                throw new InvalidArgumentValueException(s"'$name <path>' : invalid path -> $value")

            this._renderers += new FileRenderer(value.get)
        }
        case _ => throw new UnknownArgumentException(s"Sorry, I don't recognize this argument '$name' :(")
    }

    /**
     * Firstly clears all option variables
     * Joins arguments with their values if needed and then calls parseArg on each one
     * Before return checks if all mandatory arguments were provided
     *
     * @param args array of original arguments
     * @return self -> just for more convenient usage
     */
    def setup(args: Array[String]): this.type =
    {
        this._loader = None
        this._filters.clear()
        this._renderers.clear()

        var arg: Option[String] = None

        for (i <- args)
        {
            if (arg.isDefined)
            {
                if (!i.startsWith("--"))
                {
                    this.parseArg(arg.get, Some(i.toLowerCase))
                    arg = None
                }
                else
                {
                    this.parseArg(arg.get)
                    arg = Some(i.toLowerCase)
                }
            }
            else
                arg = Some(i.toLowerCase)
        }

        if (arg.isDefined)
            this.parseArg(arg.get)

        if(this._loader.isEmpty)
            throw new MissingMandatoryArgumentException("'--image <path>'")

        if(this._renderers.isEmpty)
            throw new MissingMandatoryArgumentException("'--output-file <path>' & '--output-console' -> one is mandatory")

        this
    }

    /**
     * Helper method for checking allowed argument values
     *
     * @param value value to check
     * @param regex regex describing allowed values
     * @return true if value isn't empty a matches regex, false otherwise
     */
    def validate(value: Option[String], regex: String): Boolean = value.isDefined && value.get.matches(regex)

    /**
     * Private helper variable for ImageLoader
     */
    private var _loader: Option[ImageLoader] = None

    /**
     * @return image loader
     */
    override def loader: ImageLoader = this._loader.get

    /**
     * Private helper variable for Filters
     */
    private val _filters: ListBuffer[Filter] = ListBuffer.empty

    /**
     * @return list of filters to use
     */
    override def filters: List[Filter] = this._filters.toList

    /**
     * Private helper variable for OutputRenderers
     */
    private val _renderers: ListBuffer[OutputRenderer] = ListBuffer.empty

    /**
     * @return list of output renderers to use
     */
    override def renderers: List[OutputRenderer] = this._renderers.toList
}

/**
 * Helper for more convenient usage
 */
object ConsoleInputParser
{
    def apply(args: Array[String]): ConsoleInputParser = new ConsoleInputParser().setup(args)
}
