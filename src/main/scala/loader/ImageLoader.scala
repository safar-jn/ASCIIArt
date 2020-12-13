package loader

import model.Image

/**
 * Generic prescription for all ImageLoaders
 */
trait ImageLoader extends
{
    /**
     * Loads an image from external source and provides Image object for further processing
     *
     * @return loaded Image
     */
    def load: Image
}
