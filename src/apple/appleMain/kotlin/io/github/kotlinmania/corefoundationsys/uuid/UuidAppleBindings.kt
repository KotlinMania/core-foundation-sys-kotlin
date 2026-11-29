@file:OptIn(kotlinx.cinterop.ExperimentalForeignApi::class)

package io.github.kotlinmania.corefoundationsys.uuid

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import kotlinx.cinterop.CPointed
import kotlinx.cinterop.cValue
import kotlinx.cinterop.reinterpret
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong
import kotlinx.cinterop.useContents
import platform.CoreFoundation.CFUUIDBytes as NativeCFUUIDBytes
import platform.CoreFoundation.CFUUIDCreate as cfUUIDCreateNative
import platform.CoreFoundation.CFUUIDCreateFromUUIDBytes as cfUUIDCreateFromUUIDBytesNative
import platform.CoreFoundation.CFUUIDCreateString as cfUUIDCreateStringNative
import platform.CoreFoundation.CFUUIDGetTypeID as cfUUIDGetTypeIDNative
import platform.CoreFoundation.CFUUIDGetUUIDBytes as cfUUIDGetUUIDBytesNative
import platform.CoreFoundation.CFUUIDRef as NativeCFUUIDRef

public fun cFUUIDCreate(allocator: ConstPtr): ConstPtr =
    ConstPtr(cfUUIDCreateNative(allocator.rawAddress.toCPointer<CPointed>()?.reinterpret())?.toLong() ?: 0L)

public fun cFUUIDCreateFromUUIDBytes(allocator: ConstPtr, bytes: CFUUIDBytes): ConstPtr {
    val raw =
        cValue<NativeCFUUIDBytes> {
            byte0 = bytes.byte0
            byte1 = bytes.byte1
            byte2 = bytes.byte2
            byte3 = bytes.byte3
            byte4 = bytes.byte4
            byte5 = bytes.byte5
            byte6 = bytes.byte6
            byte7 = bytes.byte7
            byte8 = bytes.byte8
            byte9 = bytes.byte9
            byte10 = bytes.byte10
            byte11 = bytes.byte11
            byte12 = bytes.byte12
            byte13 = bytes.byte13
            byte14 = bytes.byte14
            byte15 = bytes.byte15
        }
    return ConstPtr(cfUUIDCreateFromUUIDBytesNative(allocator.rawAddress.toCPointer<CPointed>()?.reinterpret(), raw)?.toLong() ?: 0L)
}

public fun cFUUIDCreateString(allocator: ConstPtr, uid: ConstPtr): ConstPtr {
    val ref: NativeCFUUIDRef? = uid.rawAddress.toCPointer<CPointed>()?.reinterpret()
    return ConstPtr(cfUUIDCreateStringNative(allocator.rawAddress.toCPointer<CPointed>()?.reinterpret(), ref)?.toLong() ?: 0L)
}

public fun cFUUIDGetUUIDBytes(uuid: ConstPtr): CFUUIDBytes {
    val ref: NativeCFUUIDRef? = uuid.rawAddress.toCPointer<CPointed>()?.reinterpret()
    return cfUUIDGetUUIDBytesNative(ref).useContents {
        CFUUIDBytes(
            byte0 = byte0,
            byte1 = byte1,
            byte2 = byte2,
            byte3 = byte3,
            byte4 = byte4,
            byte5 = byte5,
            byte6 = byte6,
            byte7 = byte7,
            byte8 = byte8,
            byte9 = byte9,
            byte10 = byte10,
            byte11 = byte11,
            byte12 = byte12,
            byte13 = byte13,
            byte14 = byte14,
            byte15 = byte15,
        )
    }
}

public fun cFUUIDGetTypeID(): ULong = cfUUIDGetTypeIDNative()
