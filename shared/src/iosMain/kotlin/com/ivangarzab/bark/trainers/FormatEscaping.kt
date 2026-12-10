package com.ivangarzab.bark.trainers

/**
 * Escapes '%' so a log message passed to NSLog as its format string prints verbatim,
 * instead of having its '%' sequences parsed as format specifiers (garbled output or a crash).
 */
internal fun String.escapeFormatSpecifiers(): String = replace("%", "%%")
