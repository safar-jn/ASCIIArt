package parser

import converter.{AsciiConverter, DetailAsciiConverter}
import filter.Filter
import loader.ImageLoader
import renderer.OutputRenderer

/**
 * Generic prescription for all input parsers
 */
trait InputParser
{
    /**
     * Additional input exceptions
     */
    final case class UnknownArgumentException(msg: String = "") extends RuntimeException(msg)
    final case class InvalidArgumentValueException(msg: String = "") extends RuntimeException(msg)
    final case class MissingMandatoryArgumentException(msg: String = "") extends RuntimeException(msg)

    /**
     * @return image loader
     */
    def loader: Option[ImageLoader]

    /**
     * @return ASCII converter
     */
    def converter: AsciiConverter = new DetailAsciiConverter

    /**
     * @return list of filters to use
     */
    def filters: List[Filter] = List.empty

    /**
     * @return list of output renderers to use
     */
    def renderers: List[OutputRenderer]
}
