package parser

import scala.collection.mutable.ListBuffer

/**
 * Generic prescription for all parsers
 *
 * @tparam IN  - generic parameter specifying type of the original item
 * @tparam OUT - generic parameter specifying type of the parsed item
 */
trait Parser[IN, OUT]
{
    /**
     * Parses single item of type IN into an item of type OUT
     *
     * @param item - original item to parse
     * @return parsed item
     */
    def parseSingle(item: IN): OUT

    /**
     * Default implementation: Takes an iterable collection and calls parseSingle() on each item
     *
     * @param items - collection of original items
     * @return collection of parsed items
     */
    def parseMultiple(items: Iterable[IN]): Iterable[OUT] =
    {
        val buffer: ListBuffer[OUT] = ListBuffer.empty

        for (item <- items)
            buffer += this.parseSingle(item)

        buffer.toList
    }
}
