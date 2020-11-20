package loader.file

/**
 * Extension to for JPG files
 *
 * @param path - path to the file
 */
class JpgFileLoader(path: String) extends ImageFileLoader(path)
{
    require(
        path.toLowerCase.endsWith(".jpg") || path.toLowerCase.endsWith(".jpeg"),
        "Path must end with '.jpg' or '.jpeg'"
    )
}
