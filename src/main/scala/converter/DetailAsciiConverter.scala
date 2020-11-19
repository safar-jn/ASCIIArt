package converter

/**
 * AsciiConverter using the 10 levels of gray method with Paul Borke set
 */
object DetailAsciiConverter extends AsciiConverter
{
    override val _set: List[Char] = """$@B%8&WM#*oahkbdpqwmZO0QLCJUYXzcvunxrjft/\|()1{}[]?-_+~<>i!lI;:,"^`'. """.toList
}
