package loader.file

import org.scalatest.FunSuite

class ImageFileLoaderTest extends FunSuite
{
    test("__ImageFileLoader_FileDoesNotExistException__")
    {
        // workaround for code coverage, otherwise missing whole class
        assert((new FileDoesNotExistException).getMessage == "")
    }
}
