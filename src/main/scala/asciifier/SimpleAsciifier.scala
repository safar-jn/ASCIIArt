package asciifier

/**
 * Extension of AsciiConverter using the 10 levels of gray method with 10 basic characters
 */
class SimpleAsciifier extends Asciifier
{
    /**
     * List containing chars used for the resulting ASCII image
     */
    override val charset: List[Char] = """@%#*+=-:. """.toList
}
