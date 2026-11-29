package io.github.kotlinmania.corefoundationsys.numberformatter

import io.github.kotlinmania.corefoundationsys.base.CFTypeID

public object CFNumberFormatter {
    public const val TYPE_ID: CFTypeID = 52L

    public fun getTypeID(): CFTypeID = TYPE_ID

    public const val CURRENCY_CODE: CFNumberFormatterKey = "kCFNumberFormatterCurrencyCode"
    public const val DECIMAL_SEPARATOR: CFNumberFormatterKey = "kCFNumberFormatterDecimalSeparator"
    public const val CURRENCY_DECIMAL_SEPARATOR: CFNumberFormatterKey = "kCFNumberFormatterCurrencyDecimalSeparator"
    public const val ALWAYS_SHOW_DECIMAL_SEPARATOR: CFNumberFormatterKey = "kCFNumberFormatterAlwaysShowDecimalSeparator"
    public const val GROUPING_SEPARATOR: CFNumberFormatterKey = "kCFNumberFormatterGroupingSeparator"
    public const val USE_GROUPING_SEPARATOR: CFNumberFormatterKey = "kCFNumberFormatterUseGroupingSeparator"
    public const val PERCENT_SYMBOL: CFNumberFormatterKey = "kCFNumberFormatterPercentSymbol"
    public const val ZERO_SYMBOL: CFNumberFormatterKey = "kCFNumberFormatterZeroSymbol"
    public const val NA_N_SYMBOL: CFNumberFormatterKey = "kCFNumberFormatterNaNSymbol"
    public const val INFINITY_SYMBOL: CFNumberFormatterKey = "kCFNumberFormatterInfinitySymbol"
    public const val MINUS_SIGN: CFNumberFormatterKey = "kCFNumberFormatterMinusSign"
    public const val PLUS_SIGN: CFNumberFormatterKey = "kCFNumberFormatterPlusSign"
    public const val CURRENCY_SYMBOL: CFNumberFormatterKey = "kCFNumberFormatterCurrencySymbol"
    public const val EXPONENT_SYMBOL: CFNumberFormatterKey = "kCFNumberFormatterExponentSymbol"
    public const val MIN_INTEGER_DIGITS: CFNumberFormatterKey = "kCFNumberFormatterMinIntegerDigits"
    public const val MAX_INTEGER_DIGITS: CFNumberFormatterKey = "kCFNumberFormatterMaxIntegerDigits"
    public const val MIN_FRACTION_DIGITS: CFNumberFormatterKey = "kCFNumberFormatterMinFractionDigits"
    public const val MAX_FRACTION_DIGITS: CFNumberFormatterKey = "kCFNumberFormatterMaxFractionDigits"
    public const val GROUPING_SIZE: CFNumberFormatterKey = "kCFNumberFormatterGroupingSize"
    public const val SECONDARY_GROUPING_SIZE: CFNumberFormatterKey = "kCFNumberFormatterSecondaryGroupingSize"
    public const val ROUNDING_MODE: CFNumberFormatterKey = "kCFNumberFormatterRoundingMode"
    public const val ROUNDING_INCREMENT: CFNumberFormatterKey = "kCFNumberFormatterRoundingIncrement"
    public const val FORMAT_WIDTH: CFNumberFormatterKey = "kCFNumberFormatterFormatWidth"
    public const val PADDING_POSITION: CFNumberFormatterKey = "kCFNumberFormatterPaddingPosition"
    public const val PADDING_CHARACTER: CFNumberFormatterKey = "kCFNumberFormatterPaddingCharacter"
    public const val DEFAULT_FORMAT: CFNumberFormatterKey = "kCFNumberFormatterDefaultFormat"
    public const val MULTIPLIER: CFNumberFormatterKey = "kCFNumberFormatterMultiplier"
    public const val POSITIVE_PREFIX: CFNumberFormatterKey = "kCFNumberFormatterPositivePrefix"
    public const val POSITIVE_SUFFIX: CFNumberFormatterKey = "kCFNumberFormatterPositiveSuffix"
    public const val NEGATIVE_PREFIX: CFNumberFormatterKey = "kCFNumberFormatterNegativePrefix"
    public const val NEGATIVE_SUFFIX: CFNumberFormatterKey = "kCFNumberFormatterNegativeSuffix"
    public const val PER_MILL_SYMBOL: CFNumberFormatterKey = "kCFNumberFormatterPerMillSymbol"
    public const val INTERNATIONAL_CURRENCY_SYMBOL: CFNumberFormatterKey = "kCFNumberFormatterInternationalCurrencySymbol"
    public const val CURRENCY_GROUPING_SEPARATOR: CFNumberFormatterKey = "kCFNumberFormatterCurrencyGroupingSeparator"
    public const val IS_LENIENT: CFNumberFormatterKey = "kCFNumberFormatterIsLenient"
    public const val USE_SIGNIFICANT_DIGITS: CFNumberFormatterKey = "kCFNumberFormatterUseSignificantDigits"
    public const val MIN_SIGNIFICANT_DIGITS: CFNumberFormatterKey = "kCFNumberFormatterMinSignificantDigits"
    public const val MAX_SIGNIFICANT_DIGITS: CFNumberFormatterKey = "kCFNumberFormatterMaxSignificantDigits"
}
