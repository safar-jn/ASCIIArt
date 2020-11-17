package input.console

/**
 * This file contains class/object definitions for all individual args
 *  case class => arg with value; also checks for allowed values
 *  case object => arg without value
 */
sealed trait Argument

/**
 * Class for --image argument
 *
 * @param path - string with path of the original file;
 */
final case class ImageArgument(path: String) extends Argument
{
    require(
                            // regex for DOS, UNIX, UNC path
        path.matches("""^(?:(?:(?:\w:)?(?:\\|\/)?)|(?:\\\\))?(?:[^\\\/:<>|*?"]+(?:\\|\/)?)*$""") && !path.isEmpty,
        "Invalid --image value : must be valid path"
    )
}

/**
 * Class for --rotate argument
 *
 * @param origValue - string with original value -> if(+-Integer) this.degrees = origValue.toInt
 */
final case class RotateArgument(origValue: String) extends Argument
{
    require(origValue.matches("""(\+|-)?[\d]+"""), "Invalid --rotate value : must be '(+-)Integer'")
    val degrees: Int = origValue.toInt
}

/**
 * Class for --scale argument
 *
 * @param origValue - string with original value -> if(0.25 || 1 || 4) this.scale = origValue.toFloat
 */
final case class ScaleArgument(origValue: String) extends Argument
{
    require(origValue.matches("""(0?.25|1|4)"""), "Invalid --scale value : must be '0.25' or '1' or '4'")
    val scale: Float = origValue.toFloat
}

/**
 * Object for --invert argument
 */
case object InvertArgument extends Argument

/**
 * Class for --flip argument
 *
 * @param origValue - string with original value -> if(x || y) this.axis = origValue.charAt(0)
 */
final case class FlipArgument(origValue: String) extends Argument
{
    require(origValue.matches("""(x|y)"""), "Invalid --flip value : must be 'x' or 'y'")
    val axis: Char = origValue.charAt(0)
}

/**
 * Class for --brightness argument
 *
 * @param origValue - string with original value -> if(+-Integer) this.brightness = origValue.toInt
 */
final case class BrightnessArgument(origValue: String) extends Argument
{
    require(origValue.matches("""(\+|-)?[\d]+"""), "Invalid --brightness value : must be '(+-)Integer'")
    val brightness: Int = origValue.toInt match
    {
        case x if x < 0 => 0
        case x if x > 255 => 255
        case _ => origValue.toInt
    }
}

/**
 * Object for --output-console argument
 */
case object OutputConsoleArgument extends Argument

/**
 * Class for --output-file argument
 *
 * @param path - string with path for the output file
 */
final case class OutputFileArgument(path: String) extends Argument
{
    require(
                            // regex for DOS, UNIX, UNC path
        path.matches("""^(?:(?:(?:\w:)?(?:\\|\/)?)|(?:\\\\))?(?:[^\\\/:<>|*?"]+(?:\\|\/)?)*$""") && !path.isEmpty,
        "Invalid --output-file value : must be valid path"
    )
}
