// port-lint: source bundle.rs
package io.github.kotlinmania.corefoundationsys.bundle

import io.github.kotlinmania.corefoundationsys.base.CFUInt32
import io.github.kotlinmania.corefoundationsys.string.CFStringRef

public class __CFBundle

public typealias CFBundleRef = __CFBundle
public typealias CFPlugInRef = __CFBundle
public typealias CFBundleRefNum = Int

public const val K_CF_BUNDLE_EXECUTABLE_ARCHITECTURE_I386: CFUInt32 = 0x00000007u
public const val K_CF_BUNDLE_EXECUTABLE_ARCHITECTURE_PPC: CFUInt32 = 0x00000012u
public const val K_CF_BUNDLE_EXECUTABLE_ARCHITECTURE_X86_64: CFUInt32 = 0x01000007u
public const val K_CF_BUNDLE_EXECUTABLE_ARCHITECTURE_PPC64: CFUInt32 = 0x01000012u

public fun CFCopyLocalizedString(key: CFStringRef?, comment: CFStringRef?): CFStringRef? = key

public fun CFCopyLocalizedStringFromTable(key: CFStringRef?, tbl: CFStringRef?, comment: CFStringRef?): CFStringRef? = key

public fun CFCopyLocalizedStringFromTableInBundle(
    key: CFStringRef?,
    tbl: CFStringRef?,
    bundle: CFBundleRef?,
    comment: CFStringRef?,
): CFStringRef? = key

public fun CFCopyLocalizedStringWithDefaultValue(
    key: CFStringRef?,
    tbl: CFStringRef?,
    bundle: CFBundleRef?,
    value: CFStringRef?,
    comment: CFStringRef?,
): CFStringRef? = value ?: key
