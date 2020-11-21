package converter

/**
 * Extension of AsciiConverter using the 10 levels of gray method with 10 basic characters
 */
class SimpleAsciiConverter extends AsciiConverter
{
    /**
     * List containing chars used for the resulting ASCII image
     */
    override val _set: List[Char] = """@%#*+=-:. """.toList
}
