// port-lint: source number_formatter.rs
package io.github.kotlinmania.corefoundationsys.numberformatter

import io.github.kotlinmania.corefoundationsys.base.CFIndex
import io.github.kotlinmania.corefoundationsys.base.CFOptionFlags

public class __CFNumberFormatter
public typealias CFNumberFormatterRef = __CFNumberFormatter

public typealias CFNumberFormatterKey = String
public typealias CFNumberFormatterStyle = CFIndex
public typealias CFNumberFormatterOptionFlags = CFOptionFlags
public typealias CFNumberFormatterRoundingMode = CFIndex
public typealias CFNumberFormatterPadPosition = CFIndex

public const val kCFNumberFormatterNoStyle: CFNumberFormatterStyle = 0
public const val kCFNumberFormatterDecimalStyle: CFNumberFormatterStyle = 1
public const val kCFNumberFormatterCurrencyStyle: CFNumberFormatterStyle = 2
public const val kCFNumberFormatterPercentStyle: CFNumberFormatterStyle = 3
public const val kCFNumberFormatterScientificStyle: CFNumberFormatterStyle = 4
public const val kCFNumberFormatterSpellOutStyle: CFNumberFormatterStyle = 5

public const val kCFNumberFormatterParseIntegersOnly: CFNumberFormatterOptionFlags = 1L

public const val kCFNumberFormatterRoundCeiling: CFNumberFormatterRoundingMode = 0
public const val kCFNumberFormatterRoundFloor: CFNumberFormatterRoundingMode = 1
public const val kCFNumberFormatterRoundDown: CFNumberFormatterRoundingMode = 2
public const val kCFNumberFormatterRoundUp: CFNumberFormatterRoundingMode = 3
public const val kCFNumberFormatterRoundHalfEven: CFNumberFormatterRoundingMode = 4
public const val kCFNumberFormatterRoundHalfDown: CFNumberFormatterRoundingMode = 5
public const val kCFNumberFormatterRoundHalfUp: CFNumberFormatterRoundingMode = 6

public const val kCFNumberFormatterPadBeforePrefix: CFNumberFormatterPadPosition = 0
public const val kCFNumberFormatterPadAfterPrefix: CFNumberFormatterPadPosition = 1
public const val kCFNumberFormatterPadBeforeSuffix: CFNumberFormatterPadPosition = 2
public const val kCFNumberFormatterPadAfterSuffix: CFNumberFormatterPadPosition = 3
