@file:OptIn(kotlinx.cinterop.ExperimentalForeignApi::class)

package io.github.kotlinmania.corefoundationsys.base

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import kotlinx.cinterop.CFunction
import kotlinx.cinterop.COpaquePointer
import kotlinx.cinterop.CPointer
import kotlinx.cinterop.invoke
import kotlinx.cinterop.reinterpret
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong
import platform.posix.dlsym
import platform.CoreFoundation.CFAllocatorGetDefault as cfAllocatorGetDefaultNative
import platform.CoreFoundation.CFAllocatorGetTypeID as cfAllocatorGetTypeIDNative
import platform.CoreFoundation.CFCopyTypeIDDescription as cfCopyTypeIDDescriptionNative
import platform.CoreFoundation.CFNullGetTypeID as cfNullGetTypeIDNative
import platform.CoreFoundation.kCFAllocatorDefault as kCFAllocatorDefaultNative
import platform.CoreFoundation.kCFAllocatorMalloc as kCFAllocatorMallocNative
import platform.CoreFoundation.kCFAllocatorMallocZone as kCFAllocatorMallocZoneNative
import platform.CoreFoundation.kCFAllocatorNull as kCFAllocatorNullNative
import platform.CoreFoundation.kCFAllocatorSystemDefault as kCFAllocatorSystemDefaultNative
import platform.CoreFoundation.kCFAllocatorUseContext as kCFAllocatorUseContextNative
import platform.CoreFoundation.kCFNull as kCFNullNative

private val rtldDefault: COpaquePointer? = (-2L).toCPointer<kotlinx.cinterop.CPointed>()

private fun COpaquePointer?.toConstPtr(): ConstPtr = ConstPtr(this?.toLong() ?: 0L)

private val cfGetAllocatorSym: CPointer<CFunction<(COpaquePointer?) -> COpaquePointer?>> by lazy {
    checkNotNull(dlsym(rtldDefault, "CFGetAllocator")).reinterpret()
}

private val cfCopyDescriptionSym: CPointer<CFunction<(COpaquePointer?) -> COpaquePointer?>> by lazy {
    checkNotNull(dlsym(rtldDefault, "CFCopyDescription")).reinterpret()
}

private val cfEqualSym: CPointer<CFunction<(COpaquePointer?, COpaquePointer?) -> UByte>> by lazy {
    checkNotNull(dlsym(rtldDefault, "CFEqual")).reinterpret()
}

private val cfGetRetainCountSym: CPointer<CFunction<(COpaquePointer?) -> Long>> by lazy {
    checkNotNull(dlsym(rtldDefault, "CFGetRetainCount")).reinterpret()
}

private val cfGetTypeIDSym: CPointer<CFunction<(COpaquePointer?) -> ULong>> by lazy {
    checkNotNull(dlsym(rtldDefault, "CFGetTypeID")).reinterpret()
}

private val cfHashSym: CPointer<CFunction<(COpaquePointer?) -> ULong>> by lazy {
    checkNotNull(dlsym(rtldDefault, "CFHash")).reinterpret()
}

private val cfReleaseSym: CPointer<CFunction<(COpaquePointer?) -> Unit>> by lazy {
    checkNotNull(dlsym(rtldDefault, "CFRelease")).reinterpret()
}

private val cfRetainSym: CPointer<CFunction<(COpaquePointer?) -> COpaquePointer?>> by lazy {
    checkNotNull(dlsym(rtldDefault, "CFRetain")).reinterpret()
}

private val cfShowSym: CPointer<CFunction<(COpaquePointer?) -> Unit>> by lazy {
    checkNotNull(dlsym(rtldDefault, "CFShow")).reinterpret()
}

public val K_CF_ALLOCATOR_DEFAULT: ConstPtr
    get() = kCFAllocatorDefaultNative.toConstPtr()

public val K_CF_ALLOCATOR_SYSTEM_DEFAULT: ConstPtr
    get() = kCFAllocatorSystemDefaultNative.toConstPtr()

public val K_CF_ALLOCATOR_MALLOC: ConstPtr
    get() = kCFAllocatorMallocNative.toConstPtr()

public val K_CF_ALLOCATOR_MALLOC_ZONE: ConstPtr
    get() = kCFAllocatorMallocZoneNative.toConstPtr()

public val K_CF_ALLOCATOR_NULL: ConstPtr
    get() = kCFAllocatorNullNative.toConstPtr()

public val K_CF_ALLOCATOR_USE_CONTEXT: ConstPtr
    get() = kCFAllocatorUseContextNative.toConstPtr()

public val K_CF_NULL: ConstPtr
    get() = kCFNullNative.toConstPtr()

public fun cFAllocatorGetDefault(): ConstPtr = cfAllocatorGetDefaultNative().toConstPtr()

public fun cFAllocatorGetTypeID(): ULong = cfAllocatorGetTypeIDNative()

public fun cFNullGetTypeID(): ULong = cfNullGetTypeIDNative()

public fun cFCopyTypeIDDescription(typeId: ULong): ConstPtr = cfCopyTypeIDDescriptionNative(typeId).toConstPtr()

public fun cFGetAllocator(cf: ConstPtr): ConstPtr = cfGetAllocatorSym(cf.rawAddress.toCPointer<kotlinx.cinterop.CPointed>()).toConstPtr()

public fun cFCopyDescription(cf: ConstPtr): ConstPtr = cfCopyDescriptionSym(cf.rawAddress.toCPointer<kotlinx.cinterop.CPointed>()).toConstPtr()

public fun cFEqual(cf1: ConstPtr, cf2: ConstPtr): UByte =
    if (cfEqualSym(cf1.rawAddress.toCPointer<kotlinx.cinterop.CPointed>(), cf2.rawAddress.toCPointer<kotlinx.cinterop.CPointed>()) != 0u.toUByte()) 1u else 0u

public fun cFGetRetainCount(cf: ConstPtr): Long = cfGetRetainCountSym(cf.rawAddress.toCPointer<kotlinx.cinterop.CPointed>())

public fun cFGetTypeID(cf: ConstPtr): ULong = cfGetTypeIDSym(cf.rawAddress.toCPointer<kotlinx.cinterop.CPointed>())

public fun cFHash(cf: ConstPtr): ULong = cfHashSym(cf.rawAddress.toCPointer<kotlinx.cinterop.CPointed>())

public fun cFRelease(cf: ConstPtr) {
    cfReleaseSym(cf.rawAddress.toCPointer<kotlinx.cinterop.CPointed>())
}

public fun cFRetain(cf: ConstPtr): ConstPtr = cfRetainSym(cf.rawAddress.toCPointer<kotlinx.cinterop.CPointed>()).toConstPtr()

public fun cFShow(obj: ConstPtr) {
    cfShowSym(obj.rawAddress.toCPointer<kotlinx.cinterop.CPointed>())
}
