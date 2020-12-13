package asciifier

/**
 * Extension of Asciifier using the 10 levels of gray method with 10 basic characters
 */
class SimpleAsciifier extends Asciifier
{
    /**
     * List containing chars used for the resulting ASCII image
     */
    override protected val charset: List[Char] = """@%#*+=-:. """.toList
}
