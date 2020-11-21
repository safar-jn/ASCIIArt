package parser

import filter.{BrightnessFilter, Filter, FlipFilter, InvertFilter, RotateFilter, ScaleFilter}
import loader.ImageLoader
import loader.file.{GifFileLoader, JpgFileLoader, PngFileLoader}
import renderer.{ConsoleRenderer, FileRenderer, OutputRenderer}

/**
 * Extension for parsing input in form of console arguments
 */
object ConsoleInputParser extends InputParser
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
                throw InvalidArgumentValueException(s"'$name <path>' : invalid path -> $value")

            value.get match
            {
                case x if x.endsWith(".jpg") || x.endsWith(".jpeg") => this.loader = Some(new JpgFileLoader(value.get))
                case x if x.endsWith(".png") => this.loader = Some(new PngFileLoader(value.get))
                case x if x.endsWith(".gif") => this.loader = Some(new GifFileLoader(value.get))
                case _ => throw InvalidArgumentValueException(s"'$name <path>' : unsupported file type -> $value")
            }
        }
        case "--rotate" =>
        {
            if(!validate(value, """(\+|-)?[\d]+"""))
                throw InvalidArgumentValueException(s"'$name <degrees>' : invalid degrees -> $value")

            this.filters = this.filters :+ new RotateFilter(value.get.toInt)
        }
        case "--scale" =>
        {
            if(!validate(value, """\d*.\d+"""))
                throw InvalidArgumentValueException(s"'$name <scale>' : invalid scale -> $value")

            this.filters = this.filters :+ new ScaleFilter(value.get.toDouble)
        }
        case "--invert" =>
        {
            if(value.isDefined)
                throw InvalidArgumentValueException(s"$name can't have a value")

            this.filters = this.filters :+ new InvertFilter
        }
        case "--flip" =>
        {
            if(!validate(value, """(?i)[xy]"""))
                throw InvalidArgumentValueException(s"'$name <axis>' : invalid axis -> $value")

            this.filters = this.filters :+ new FlipFilter(value.get(0))
        }
        case "--brightness" =>
        {
            if(!validate(value, """(\+|-)?[\d]+"""))
                throw InvalidArgumentValueException(s"'$name <brightness>' : invalid brightness -> $value")

            this.filters = this.filters :+ new BrightnessFilter(value.get.toInt)
        }
        case "--output-console" =>
        {
            if(value.isDefined)
                throw InvalidArgumentValueException(s"$name can't have a value")

            this.renderers = this.renderers :+ new ConsoleRenderer
        }
        case "--output-file" =>
        {
            if(!validate(value, """^(?:(?:(?:\w:)?(?:\\|\/)?)|(?:\\\\))?(?:[^\\\/:<>|*?"]+(?:\\|\/)?)*$"""))
                throw InvalidArgumentValueException(s"'$name <path>' : invalid path -> $value")

            this.renderers = this.renderers :+ new FileRenderer(value.get)
        }
    }

    /**
     * Joins arguments with their values if needed and then calls parseArg on each one
     * Before return checks if all mandatory arguments were provided
     *
     * @param args array of original arguments
     * @return self -> just for more convenient usage
     */
    def setup(args: Array[String]): this.type =
    {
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

        // tohle podle me bude broken kdyz bude posledni argument s value -> otestovat
        if (arg.isDefined)
            this.parseArg(arg.get)

        if(this.loader.isEmpty)
            throw MissingMandatoryArgumentException("'--image <path>'")

        if(this.renderers.isEmpty)
            throw MissingMandatoryArgumentException("'--output-file <path>' & '--output-console' -> one is mandatory")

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
     * @return image loader
     */
    override var loader: Option[ImageLoader] = None

    /**
     * @return list of filters to use
     */
    override var filters: List[Filter] = List.empty

    /**
     * @return list of output renderers to use
     */
    override var renderers: List[OutputRenderer] = List.empty
}
