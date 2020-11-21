package loader

import model.Image

/**
 * Generic prescription for all image loaders
 */
trait ImageLoader extends
{
    /**
     * Loads an image from external source and provides Image object for further processing
     *
     * @return loaded image
     */
    def load: Image
}
