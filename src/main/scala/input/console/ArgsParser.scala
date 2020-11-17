package input.console

import input.Parser
import scala.collection.mutable.ListBuffer

/**
 * Additional more specific exceptions
 */
final case class UnknownArgumentException(msg: String = "") extends RuntimeException(msg)
final case class MissingMandatoryArgumentException(msg: String = "") extends RuntimeException(msg)

/**
 * Parser for console arguments
 */
class ArgsParser extends Parser[String, Argument]
{
    /**
     * Parses single string in format "--name:value" into an argument
     *
     * @param item - original string to parse
     * @return specific parsed argument
     */
    override def parseSingle(item: String): Argument =
    {
        var arg: Array[String] = item.split(":")
        if(arg.length < 2)
            arg = arg.appended("")

        arg(0) match
        {
            case "--image" => ImageArgument(arg(1))
            case "--rotate" => RotateArgument(arg(1))
            case "--scale" => ScaleArgument(arg(1))
            case "--invert" => InvertArgument
            case "--flip" => FlipArgument(arg(1))
            case "--brightness" => BrightnessArgument(arg(1))
            case "--output-console" => OutputConsoleArgument
            case "--output-file" => OutputFileArgument(arg(1))
            case _ => throw new UnknownArgumentException
        }
    }

    /**
     * Takes all args, combines them with their values if needed and then parses them one by one;
     * Before return checks if at least mandatory args are present;
     *
     * @param items - collection of args
     * @return list of parsed args
     */
    override def parseMultiple(items: Iterable[String]): List[Argument] =
    {
        val parsedArgs: ListBuffer[Argument] = ListBuffer.empty

        var arg: String = ""
        var missingImageArg: Boolean = true
        var missingOutputArg: Boolean = true

        for(i <- items)
        {
            if(!arg.isEmpty)
            {
                if(!i.startsWith("--"))
                {
                    parsedArgs += this.parseSingle(arg + i)
                    arg = ""
                }
                else
                {
                    parsedArgs += this.parseSingle(arg)
                    arg = i + ":"
                }
            }
            else
            {
                arg = i + ":"
            }
        }

        if(!arg.isEmpty)
        {
            parsedArgs += this.parseSingle(arg)
        }

        for(arg <- parsedArgs)
        {
            arg match
            {
                case ImageArgument(_) => missingImageArg = false
                case OutputConsoleArgument | OutputFileArgument(_) => missingOutputArg = false
                case _ =>
            }
        }

        if(missingImageArg || missingOutputArg)
            throw new MissingMandatoryArgumentException

        parsedArgs.toList
    }
}
