package loader

import image.Image

/**
 * Generic prescription for all image loaders
 */
trait ImageLoader extends
{
    /**
     * Method that provides an Image for further processing
     *
     * @return loaded image
     */
    def load: Image
}
