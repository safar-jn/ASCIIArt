package main

import filter.Filter
import writer.OutputWriter

/**
 * Pure data class, storing app configuration
 *
 * @param srcFile - location of the source file
 * @param filters - list of filters to apply to the image
 * @param writers - list of outputs to write the image to
 */
case class Config(srcFile: String, filters: List[Filter], writers: List[OutputWriter])
