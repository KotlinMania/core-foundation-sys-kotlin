// port-lint: source date_formatter.rs
package io.github.kotlinmania.corefoundationsys.dateformatter

import io.github.kotlinmania.corefoundationsys.base.CFIndex
import io.github.kotlinmania.corefoundationsys.base.CFOptionFlags

public class __CFDateFormatter
public typealias CFDateFormatterRef = __CFDateFormatter

public typealias CFDateFormatterKey = String
public typealias CFDateFormatterStyle = CFIndex
public typealias CFISO8601DateFormatOptions = CFOptionFlags

public const val kCFDateFormatterNoStyle: CFDateFormatterStyle = 0
public const val kCFDateFormatterShortStyle: CFDateFormatterStyle = 1
public const val kCFDateFormatterMediumStyle: CFDateFormatterStyle = 2
public const val kCFDateFormatterLongStyle: CFDateFormatterStyle = 3
public const val kCFDateFormatterFullStyle: CFDateFormatterStyle = 4
