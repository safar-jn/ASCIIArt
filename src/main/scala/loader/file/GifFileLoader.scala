package loader.file

/**
 * Extension for loading GIF files
 *
 * @param path path to a image file
 */
class GifFileLoader(path: String) extends ImageFileLoader(path)
{
    require(path.toLowerCase.endsWith(".gif"), "Path must end with '.gif'")
}
