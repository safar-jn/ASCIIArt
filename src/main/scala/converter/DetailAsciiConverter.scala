package converter

/**
 * Extension of AsciiConverter using the 10 levels of gray method with Paul Borke set
 */
class DetailAsciiConverter extends AsciiConverter
{
    /**
     * List containing chars used for the resulting ASCII image
     */
    override val _set: List[Char] = """$@B%8&WM#*oahkbdpqwmZO0QLCJUYXzcvunxrjft/\|()1{}[]?-_+~<>i!lI;:,"^`'. """.toList
}
