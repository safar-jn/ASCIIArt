package converter

/**
 * AsciiConverter using the 10 levels of gray method with 10 basic characters
 */
object SimpleAsciiConverter extends AsciiConverter
{
    override val _set: List[Char] = """@%#*+=-:. """.toList
}
