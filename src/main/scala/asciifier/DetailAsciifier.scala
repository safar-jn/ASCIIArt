package asciifier

/**
 * Extension of Asciifier using same method as '10 levels of gray', but with Paul Borke set
 */
class DetailAsciifier extends Asciifier
{
    /**
     * List containing chars used for the resulting ASCII image
     */
    override protected val charset: List[Char] =
        """$@B%8&WM#*oahkbdpqwmZO0QLCJUYXzcvunxrjft/\|()1{}[]?-_+~<>i!lI;:,"^`'. """.toList
}
