// port-lint: source locale.rs
package io.github.kotlinmania.corefoundationsys.locale

import io.github.kotlinmania.corefoundationsys.base.CFIndex

public class __CFLocale
public typealias CFLocaleRef = __CFLocale

public typealias CFLocaleIdentifier = String
public typealias CFLocaleKey = String
public typealias CFCalendarIdentifier = String
public typealias CFLocaleLanguageDirection = CFIndex

public const val kCFLocaleLanguageDirectionUnknown: CFLocaleLanguageDirection = 0
public const val kCFLocaleLanguageDirectionLeftToRight: CFLocaleLanguageDirection = 1
public const val kCFLocaleLanguageDirectionRightToLeft: CFLocaleLanguageDirection = 2
public const val kCFLocaleLanguageDirectionTopToBottom: CFLocaleLanguageDirection = 3
public const val kCFLocaleLanguageDirectionBottomToTop: CFLocaleLanguageDirection = 4
