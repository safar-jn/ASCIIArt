package loader.file

/**
 * Extension to for PNG files
 *
 * @param path - path to the file
 */
class PngFileLoader(path: String) extends ImageFileLoader(path)
{
    require(path.toLowerCase.endsWith(".png"), "Path must end with '.png'")
}
