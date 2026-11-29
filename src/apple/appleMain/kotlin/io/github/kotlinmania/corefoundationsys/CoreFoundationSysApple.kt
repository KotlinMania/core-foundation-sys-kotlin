@file:OptIn(kotlinx.cinterop.ExperimentalForeignApi::class, kotlinx.cinterop.BetaInteropApi::class)

package io.github.kotlinmania.corefoundationsys

import io.github.kotlinmania.corefoundationsys.base.CFRange
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.convert
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.pin
import kotlinx.cinterop.reinterpret
import kotlinx.cinterop.toKString
import platform.CoreFoundation.CFRangeMake
import platform.CoreFoundation.CFRelease
import platform.CoreFoundation.CFStringGetBytes as cfStringGetBytesNative
import platform.CoreFoundation.CFStringGetCStringPtr as cfStringGetCStringPtrNative
import platform.CoreFoundation.CFStringGetLength as cfStringGetLengthNative
import platform.CoreFoundation.CFTimeZoneCopySystem as cfTimeZoneCopySystemNative
import platform.CoreFoundation.CFTimeZoneGetName as cfTimeZoneGetNameNative
import platform.CoreFoundation.CFTimeZoneResetSystem as cfTimeZoneResetSystemNative

/** Opaque wrapper around an Apple `CFTimeZoneRef`. */
public class CFTimeZoneRef internal constructor(
    internal val ref: platform.CoreFoundation.CFTimeZoneRef,
)

/** Opaque wrapper around an Apple `CFStringRef`. */
public class CFStringRef internal constructor(
    internal val ref: platform.CoreFoundation.CFStringRef,
)

/**
 * Release a CoreFoundation object, matching `CFRelease(CFTypeRef)`.
 */
public fun cfRelease(ref: CFTimeZoneRef): Unit = CFRelease(ref.ref)

/**
 * Invalidate any cached system timezone, matching `CFTimeZoneResetSystem()`.
 */
public fun cfTimeZoneResetSystem(): Unit = cfTimeZoneResetSystemNative()

/**
 * Get the current system timezone, matching `CFTimeZoneCopySystem()`.
 */
public fun cfTimeZoneCopySystem(): CFTimeZoneRef? {
    val ref = cfTimeZoneCopySystemNative() ?: return null
    return CFTimeZoneRef(ref)
}

/**
 * Get the IANA name of a timezone, matching `CFTimeZoneGetName(CFTimeZoneRef)`.
 */
public fun cfTimeZoneGetName(tz: CFTimeZoneRef): CFStringRef? {
    val string = cfTimeZoneGetNameNative(tz.ref) ?: return null
    return CFStringRef(string)
}

/**
 * Try to get a pointer to the C-string representation of a CFString
 * in the requested encoding without copying, matching
 * `CFStringGetCStringPtr(CFStringRef, encoding)`.
 */
public fun cfStringGetCStringPtr(string: CFStringRef, encoding: UInt): String? {
    val ptr = cfStringGetCStringPtrNative(string.ref, encoding) ?: return null
    return ptr.toKString()
}

/**
 * Length of a CFString in UTF-16 code units, matching `CFStringGetLength(CFStringRef)`.
 */
public fun cfStringGetLength(string: CFStringRef): Int = cfStringGetLengthNative(string.ref).convert()

/**
 * Copy bytes of a CFString into [buf], matching `CFStringGetBytes(...)`.
 */
public fun cfStringGetBytes(
    string: CFStringRef,
    range: CFRange,
    encoding: UInt,
    lossByte: UByte,
    isExternalRepresentation: Boolean,
    buf: ByteArray,
    maxBufLen: Int,
): Int =
    memScoped {
        val cfRange = CFRangeMake(range.location.convert(), range.length.convert())
        val pinned = buf.pin()
        try {
            cfStringGetBytesNative(
                string.ref,
                cfRange,
                encoding,
                lossByte,
                isExternalRepresentation,
                if (buf.isNotEmpty()) pinned.addressOf(0).reinterpret() else null,
                maxBufLen.convert(),
                null,
            ).convert()
        } finally {
            pinned.unpin()
        }
    }
