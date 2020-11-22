package loader.file

import java.awt.Color
import java.awt.image.BufferedImage
import java.io.File
import java.nio.file.Paths

import model.{Image, Pixel, PixelGrid}
import javax.imageio.{IIOException, ImageIO}
import loader.ImageLoader

/**
 * More specific exceptions
 */
final class FileDoesNotExistException(msg: String = "") extends IIOException(msg)

/**
 * Generic prescription for all image loaders, loading image from a file
 *
 * @param path path to a image file
 */
abstract class ImageFileLoader(val path: String) extends ImageLoader
{
    /**
     * Just a syntax sugar for nicer code
     */
    type MutablePixelGrid = Array[Array[Pixel]]

    /**
     * Provides an Image for further processing
     * Default implementation: uses ImageIO to simply open a file, get BufferedImage
     *  and extract all pixels from that image one by one
     *
     * @return loaded image
     */
    override def load: Image =
    {
        val file = new File(this.path)

        if(!file.exists || !file.isFile)
            throw new FileDoesNotExistException(
                s"Sorry, this file doesn't exist -> ${new File(".").getCanonicalPath}/${this.path}")

        val bufferedImg: BufferedImage = ImageIO.read(file)
        val pxGrid: MutablePixelGrid = Array.ofDim[Pixel](bufferedImg.getHeight, bufferedImg.getWidth)

        for(y <- 0 until bufferedImg.getHeight; x <- 0 until bufferedImg.getWidth)
        {
            val rgb: Color = new Color(bufferedImg.getRGB(x, y))
            pxGrid(y)(x) = Pixel(rgb.getRed, rgb.getGreen, rgb.getBlue)
        }

        Image(PixelGrid(pxGrid.map(_.toVector).toVector))
    }
}
