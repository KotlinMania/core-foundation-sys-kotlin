// port-lint: source propertylist.rs
package io.github.kotlinmania.corefoundationsys.propertylist

import io.github.kotlinmania.corefoundationsys.base.CFIndex
import io.github.kotlinmania.corefoundationsys.base.CFOptionFlags

public typealias CFPropertyListRef = Any

public typealias CFPropertyListFormat = CFIndex

public const val K_CF_PROPERTY_LIST_OPEN_STEP_FORMAT: CFPropertyListFormat = 1
public const val K_CF_PROPERTY_LIST_XML_FORMAT_V1_0: CFPropertyListFormat = 100
public const val K_CF_PROPERTY_LIST_BINARY_FORMAT_V1_0: CFPropertyListFormat = 200

public typealias CFPropertyListMutabilityOptions = CFOptionFlags

public const val K_CF_PROPERTY_LIST_IMMUTABLE: CFPropertyListMutabilityOptions = 0L
public const val K_CF_PROPERTY_LIST_MUTABLE_CONTAINERS: CFPropertyListMutabilityOptions = 1L
public const val K_CF_PROPERTY_LIST_MUTABLE_CONTAINERS_AND_LEAVES: CFPropertyListMutabilityOptions = 2L
