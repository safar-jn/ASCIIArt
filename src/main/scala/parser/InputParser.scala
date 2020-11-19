package parser

import main.Config

/**
 * Generic prescription for input parsers
 *
 * @tparam IN  - generic parameter specifying type of the original item
 * @tparam OUT - generic parameter specifying type of the parsed item
 */
trait InputParser[IN, OUT] extends Parser[IN, OUT]
{
    /**
     * Takes parsed input items and returns app configuration
     *
     * @param items - parsed items
     * @return app configuration
     */
    def getConfig(items: Iterable[OUT]): Config
}
