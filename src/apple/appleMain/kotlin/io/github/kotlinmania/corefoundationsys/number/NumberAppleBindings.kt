@file:OptIn(kotlinx.cinterop.ExperimentalForeignApi::class)

package io.github.kotlinmania.corefoundationsys.number

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.CPointed
import kotlinx.cinterop.reinterpret
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong
import platform.CoreFoundation.CFBooleanGetTypeID as cfBooleanGetTypeIDNative
import platform.CoreFoundation.CFBooleanGetValue as cfBooleanGetValueNative
import platform.CoreFoundation.CFBooleanRef as NativeCFBooleanRef
import platform.CoreFoundation.CFNumberCreate as cfNumberCreateNative
import platform.CoreFoundation.CFNumberGetByteSize as cfNumberGetByteSizeNative
import platform.CoreFoundation.CFNumberGetType as cfNumberGetTypeNative
import platform.CoreFoundation.CFNumberGetTypeID as cfNumberGetTypeIDNative
import platform.CoreFoundation.CFNumberGetValue as cfNumberGetValueNative
import platform.CoreFoundation.CFNumberIsFloatType as cfNumberIsFloatTypeNative
import platform.CoreFoundation.CFNumberRef as NativeCFNumberRef
import platform.CoreFoundation.kCFBooleanFalse as kCFBooleanFalseNative
import platform.CoreFoundation.kCFBooleanTrue as kCFBooleanTrueNative

public val K_CF_BOOLEAN_TRUE: ConstPtr
    get() = ConstPtr(kCFBooleanTrueNative?.toLong() ?: 0L)

public val K_CF_BOOLEAN_FALSE: ConstPtr
    get() = ConstPtr(kCFBooleanFalseNative?.toLong() ?: 0L)

public fun cFBooleanGetValue(boolean: ConstPtr): UByte {
    val ref: NativeCFBooleanRef? = boolean.rawAddress.toCPointer<CPointed>()?.reinterpret()
    return if (cfBooleanGetValueNative(ref)) 1u else 0u
}

public fun cFBooleanGetTypeID(): ULong = cfBooleanGetTypeIDNative()

public fun cFNumberGetTypeID(): ULong = cfNumberGetTypeIDNative()

public fun cFNumberCreate(allocator: ConstPtr, theType: UInt, valuePtr: ConstPtr): ConstPtr {
    val created =
        cfNumberCreateNative(
            allocator.rawAddress.toCPointer<CPointed>()?.reinterpret(),
            theType.toLong(),
            valuePtr.rawAddress.toCPointer<CPointed>(),
        )
    return ConstPtr(created?.toLong() ?: 0L)
}

public fun cFNumberGetByteSize(number: ConstPtr): Long {
    val ref: NativeCFNumberRef? = number.rawAddress.toCPointer<CPointed>()?.reinterpret()
    return cfNumberGetByteSizeNative(ref)
}

public fun cFNumberGetType(number: ConstPtr): UInt {
    val ref: NativeCFNumberRef? = number.rawAddress.toCPointer<CPointed>()?.reinterpret()
    return cfNumberGetTypeNative(ref).toUInt()
}

public fun cFNumberGetValue(number: ConstPtr, theType: UInt, valuePtr: MutPtr): UByte {
    val ref: NativeCFNumberRef? = number.rawAddress.toCPointer<CPointed>()?.reinterpret()
    val ok = cfNumberGetValueNative(ref, theType.toLong(), valuePtr.rawAddress.toCPointer<CPointed>())
    return if (ok) 1u else 0u
}

public fun cFNumberIsFloatType(number: ConstPtr): UByte {
    val ref: NativeCFNumberRef? = number.rawAddress.toCPointer<CPointed>()?.reinterpret()
    return if (cfNumberIsFloatTypeNative(ref)) 1u else 0u
}
