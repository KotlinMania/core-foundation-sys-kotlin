@file:OptIn(kotlinx.cinterop.ExperimentalForeignApi::class)

package io.github.kotlinmania.corefoundationsys.timezone

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import kotlinx.cinterop.CPointed
import kotlinx.cinterop.reinterpret
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong
import platform.CoreFoundation.CFTimeZoneCopyDefault as cfTimeZoneCopyDefaultNative
import platform.CoreFoundation.CFTimeZoneCopySystem as cfTimeZoneCopySystemNative
import platform.CoreFoundation.CFTimeZoneGetName as cfTimeZoneGetNameNative
import platform.CoreFoundation.CFTimeZoneGetTypeID as cfTimeZoneGetTypeIDNative
import platform.CoreFoundation.CFTimeZoneRef as NativeCFTimeZoneRef
import platform.CoreFoundation.CFTimeZoneResetSystem as cfTimeZoneResetSystemNative

public fun cFTimeZoneCopySystem(): ConstPtr = ConstPtr(cfTimeZoneCopySystemNative()?.toLong() ?: 0L)

public fun cFTimeZoneCopyDefault(): ConstPtr = ConstPtr(cfTimeZoneCopyDefaultNative()?.toLong() ?: 0L)

public fun cFTimeZoneResetSystem() {
    cfTimeZoneResetSystemNative()
}

public fun cFTimeZoneGetName(tz: ConstPtr): ConstPtr {
    val ref: NativeCFTimeZoneRef? = tz.rawAddress.toCPointer<CPointed>()?.reinterpret()
    return ConstPtr(cfTimeZoneGetNameNative(ref)?.toLong() ?: 0L)
}

public fun cFTimeZoneGetTypeID(): ULong = cfTimeZoneGetTypeIDNative()
