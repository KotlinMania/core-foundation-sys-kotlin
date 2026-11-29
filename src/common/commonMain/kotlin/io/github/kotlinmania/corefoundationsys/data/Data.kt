// port-lint: source data.rs
package io.github.kotlinmania.corefoundationsys.data

import io.github.kotlinmania.corefoundationsys.base.CFOptionFlags

public class __CFData
public typealias CFDataRef = __CFData
public typealias CFMutableDataRef = __CFData

/**
 * `CFDataSearchFlags`.
 */
public typealias CFDataSearchFlags = CFOptionFlags

public const val kCFDataSearchBackwards: CFDataSearchFlags = 1L
public const val kCFDataSearchAnchored: CFDataSearchFlags = 2L
