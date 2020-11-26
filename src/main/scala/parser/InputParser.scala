package parser

import asciifier.{Asciifier, SimpleAsciifier}
import filter.Filter
import loader.ImageLoader
import renderer.OutputRenderer

/**
 * Additional input exceptions
 */
final class UnknownArgumentException(msg: String = "") extends RuntimeException(msg)
final class InvalidArgumentValueException(msg: String = "") extends RuntimeException(msg)
final class MissingMandatoryArgumentException(msg: String = "") extends RuntimeException(msg)

/**
 * Generic prescription for all input parsers
 */
trait InputParser
{
    /**
     * @return image loader
     */
    def loader: ImageLoader

    /**
     * Default implementation: SimpleAsciifier
     * @return ASCII converter
     */
    def converter: Asciifier = new SimpleAsciifier

    /**
     * Default implementation: List.empty (no filters)
     * @return list of filters to use
     */
    def filters: List[Filter] = List.empty

    /**
     * @return list of output renderers to use
     */
    def renderers: List[OutputRenderer]
}
