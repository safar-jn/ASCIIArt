package parser

import filter._
import main.Config
import writer._

import scala.collection.mutable.ListBuffer

/**
 * Additional input exceptions
 */
final case class UnknownArgumentException(msg: String = "") extends RuntimeException(msg)
final case class InvalidArgumentValueException(msg: String = "") extends RuntimeException(msg)
final case class MissingMandatoryArgumentException(msg: String = "") extends RuntimeException(msg)

/**
 * Parser for console arguments
 */
object ConsoleArgumentParser extends InputParser[String, ConsoleArgument]
{
    /**
     * Parses single item
     *      from: string in format "--argument:value"
     *      to: ConsoleArgument object
     * Unknown argument causes it to throw UnknownArgumentException
     * Invalid value causes it to throw InvalidArgumentValueException
     *
     * @param item - original string
     * @return ConsoleArgument - parsed argument with correct string value
     */
    override def parse(item: String): ConsoleArgument =
    {
        val arg: Array[String] = item.split(":", 2).appended("")

        arg(0) match
        {
            case "--image" =>
                validate(
                    arg(1),
                    """^(?:(?:(?:\w:)?(?:\\|\/)?)|(?:\\\\))?(?:[^\\\/:<>|*?"]+(?:\\|\/)?)*$""",
                    s"'${arg(0)} <path>' : invalid path"
                )
                // TODO: this probobly check at filter level
                validate(
                    arg(1),
                    """(?i).*[^\\\/:<>|*?"]+\.(jpg|jpeg|png|gif)""",
                    s"'${arg(0)} <path>' : invalid file extension -> must be '.jpg' or '.jpeg' or '.png' or '.gif'"
                )
                ImageArgument(arg(1))
            case "--rotate" =>
                validate(
                    arg(1),
                    """(\+|-)?[\d]+""",
                    s"'${arg(0)} <degrees>' : invalid degrees -> must be '(+-)Integer'"
                )
                RotateArgument(arg(1).toInt)
            case "--scale" =>
                // TODO: this probobly check at filter level; change regex for detecting floats
                validate(
                    arg(1),
                    """(0?.25|1|4)""",
                    s"'${arg(0)} <scale>' : invalid scale -> must be '0.25' or '1' or '4'"
                )
                ScaleArgument(arg(1).toDouble)
            case "--invert" =>
                if(!arg(1).isEmpty)
                    throw InvalidArgumentValueException(s"${arg(0)} can't have a value")
                InvertArgument
            case "--flip" =>
                validate(
                    arg(1),
                    """(?i)[xy]""",
                    s"'${arg(0)} <axis>' : invalid axis must be 'x' or 'y'"
                )
                FlipArgument(arg(1)(0).toLower)
            case "--brightness" =>
                validate(
                    arg(1),
                    """(\+|-)?[\d]+""",
                    s"'${arg(0)} <brightness>' : invalid brightness -> must be '(+-)Integer'"
                )
                arg(1).toInt match
                {
                    case x if x < 0 => BrightnessArgument(0)
                    case x if x > 255 => BrightnessArgument(255)
                    case _ => BrightnessArgument(arg(1).toInt)
                }
            case "--output-console" =>
                if(!arg(1).isEmpty)
                    throw InvalidArgumentValueException(s"${arg(0)} can't have a value")
                OutputConsoleArgument
            case "--output-file" =>
                validate(
                    arg(1),
                    """^(?:(?:(?:\w:)?(?:\\|\/)?)|(?:\\\\))?(?:[^\\\/:<>|*?"]+(?:\\|\/)?)*$""",
                    s"'${arg(0)} <path>' : invalid path"
                )
                // TODO: this probobly check at filter level
                validate(
                    arg(1),
                    """(?i).*[^\\\/:<>|*?"]+\.txt""",
                    s"'${arg(0)} <path>' : invalid file extension -> must be '.txt'"
                )
                OutputFileArgument(arg(1))
            case _ =>
                throw UnknownArgumentException(s"'${arg(0)}' is unknown to me :(")
        }
    }

    /**
     * Takes all console arguments, combines them with their values
     * into a string in format "--argument:value" if needed
     * and then calls parseSingle() on each one of those strings
     *
     * @param items - collection of original args
     * @return list of parsed args
     */
    override def parseMultiple(items: Iterable[String]): List[ConsoleArgument] =
    {
        val parsedArgs: ListBuffer[ConsoleArgument] = ListBuffer.empty
        var arg: String = ""

        for (i <- items)
        {
            if (!arg.isEmpty)
            {
                if (!i.startsWith("--"))
                {
                    parsedArgs += this.parse(arg + i)
                    arg = ""
                }
                else
                {
                    parsedArgs += this.parse(arg)
                    arg = i + ":"
                }
            }
            else
                arg = i + ":"
        }

        if (!arg.isEmpty)
            parsedArgs += this.parse(arg)

        parsedArgs.toList
    }

    /**
     * Takes parsed arguments and returns final app configuration;
     * For duplicate arguments takes into account only last one;
     * Before return checks for mandatory args;
     *
     * @param items - original console arguments
     * @return main.Config object, representing app configuration
     */
    override def getConfig(items: Iterable[ConsoleArgument]): Config =
    {
        val filters: ListBuffer[Filter] = ListBuffer.empty
        val writers: ListBuffer[OutputWriter] = ListBuffer.empty
        var srcFile: Option[String] = None

        for (arg <- items.toList.reverse)
        {
            arg match
            {
                case ImageArgument(v) =>
                    if(srcFile.isEmpty) srcFile = Some(v)
                case RotateArgument(v) =>
                    if(!filters.exists(f => f.isInstanceOf[RotateFilter])) filters += new RotateFilter(v)
                case ScaleArgument(v) =>
                    if(!filters.exists(f => f.isInstanceOf[ScaleFilter])) filters += new ScaleFilter(v)
                case InvertArgument =>
                    if(!filters.exists(f => f.isInstanceOf[InvertFilter])) filters += new InvertFilter
                case FlipArgument(v) =>
                    if(!filters.exists(f => f.isInstanceOf[FlipFilter] && f.asInstanceOf[FlipFilter].axis == v))
                        filters += new FlipFilter(v)
                case BrightnessArgument(v) =>
                    if(!filters.exists(f => f.isInstanceOf[BrightnessFilter])) filters += new BrightnessFilter(v)
                case OutputConsoleArgument =>
                    if(!writers.exists(f => f.isInstanceOf[ConsoleWriter])) writers += new ConsoleWriter
                case OutputFileArgument(v) =>
                    if(!writers.exists(f => f.isInstanceOf[FileWriter])) writers += new FileWriter(v)
            }
        }

        if (srcFile.isEmpty)
            throw MissingMandatoryArgumentException("'--image <path>' is missing")
        if (writers.length < 1)
            throw MissingMandatoryArgumentException(
                "'--output-file <path>' and '--output-console' is missing -> at least on is required")

        Config(srcFile.get, filters.toList, writers.toList)
    }

    /**
     * Validates given value with given regex
     * Invalidity or emptiness causes it to throw InvalidArgumentValueException
     *
     * @param value - value to validate
     * @param regex - regex for validation
     * @param errorMsg - error msg passed to exception
     */
    private def validate(value: String, regex: String, errorMsg: String): Unit =
    {
        if(value.isEmpty || !value.matches(regex))
            throw InvalidArgumentValueException(errorMsg)
    }
}
