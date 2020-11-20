package loader.file

/**
 * Extension to for GIF files
 *
 * @param path - path to the file
 */
class GifFileLoader(path: String) extends ImageFileLoader(path)
{
    require(path.toLowerCase.endsWith(".gif"), "Path must end with '.gif'")
}
