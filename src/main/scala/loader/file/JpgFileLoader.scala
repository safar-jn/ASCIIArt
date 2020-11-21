package loader.file

/**
 * Extension for loading JPG files
 *
 * @param path path to a image file
 */
class JpgFileLoader(path: String) extends ImageFileLoader(path)
{
    require(path.toLowerCase.endsWith(".jpg") || path.toLowerCase.endsWith(".jpeg"), "Path must end with '.jp(e)g''")
}
