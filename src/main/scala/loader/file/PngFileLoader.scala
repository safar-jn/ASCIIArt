package loader.file

/**
 * Extension for loading PNG files
 *
 * @param path path to a image file
 */
class PngFileLoader(path: String) extends ImageFileLoader(path)
{
    require(path.toLowerCase.endsWith(".png"), "Path must end with '.png'")
}
