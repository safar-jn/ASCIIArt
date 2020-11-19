package parser

/**
 * This file contains helper classes/objects which represents each argument
 * All are pure data classes/object with one variable -> value: Any
 */
sealed trait ConsoleArgument
{
    val value: Any = None
}

final case class ImageArgument(override val value: String) extends ConsoleArgument

final case class RotateArgument(override val value: Int) extends ConsoleArgument

final case class ScaleArgument(override val value: Double) extends ConsoleArgument

case object InvertArgument extends ConsoleArgument

final case class FlipArgument(override val value: Char) extends ConsoleArgument

final case class BrightnessArgument(override val value: Int) extends ConsoleArgument

case object OutputConsoleArgument extends ConsoleArgument

final case class OutputFileArgument(override val value: String) extends ConsoleArgument
