package loader.file

import java.awt.Color
import java.awt.image.BufferedImage
import java.io.File
import image.{Image, Pixel}
import javax.imageio.ImageIO
import loader.ImageLoader

/**
 * Generic prescription for all image loaders, loading from a file
 *
 * @param path - path to the file
 */
abstract class ImageFileLoader(val path: String) extends ImageLoader
{
    /**
     * Just a syntax sugar for more readable code
     */
    type PixelGrid = Array[Array[Pixel]]

    /**
     * Method that provides an Image for further processing
     * Default implementation: uses ImageIO to simply open a file, get BufferedImage
     *  and extract all pixels from that image one by one
     *
     * @return loaded image
     */
    override def load: Image =
    {
        val file = new File(this.path)
        val bufferedImage: BufferedImage = ImageIO.read(file)
        val pixelGrid: PixelGrid = Array.ofDim[Pixel](bufferedImage.getHeight, bufferedImage.getWidth)

        for(y <- 0 until bufferedImage.getHeight; x <- 0 until bufferedImage.getWidth)
        {
            val rgb: Color = new Color(bufferedImage.getRGB(x, y))
            pixelGrid(y)(x) = new Pixel(rgb.getRed, rgb.getGreen, rgb.getBlue)
        }

        new Image(pixelGrid)
    }
}
