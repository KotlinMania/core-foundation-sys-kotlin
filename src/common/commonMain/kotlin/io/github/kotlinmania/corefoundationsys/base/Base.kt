// port-lint: source base.rs
package io.github.kotlinmania.corefoundationsys.base

import io.github.kotlinmania.rustlang.core.cmp.Ordering
import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.CShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.CUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.CUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.CUshort
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.writeBytes

/**
 * One-byte unsigned CoreFoundation boolean value where 0 is false and non-zero is true.
 */
public typealias Boolean = CUchar
public typealias CFBoolean = CUchar

public typealias UInt8 = CUchar
public typealias CFUInt8 = CUchar

public typealias UInt16 = CUshort
public typealias CFUInt16 = CUshort

public typealias SInt16 = CShort
public typealias CFSInt16 = CShort

public typealias SInt32 = CInt
public typealias CFSInt32 = CInt

public typealias UInt32 = CUint
public typealias CFUInt32 = CUint

public typealias CFTypeID = Long

public typealias CFOptionFlags = Long

public typealias CFHashCode = Long

public typealias CFIndex = Int

public typealias BooleanType = CFBoolean

public typealias MachPortT = CFUInt32

public typealias OSStatus = Int

public typealias LangCode = CFSInt16

public typealias RegionCode = CFSInt16

public typealias UTF32Char = CFUInt32

public typealias UTF16Char = CFUInt16

public typealias UTF8Char = CFUInt8

public typealias CFAllocatorRef = Any?
public typealias CFNullRef = Any?
public typealias CFTypeRef = Any?
public typealias ConstStr255Param = ByteArray?
public typealias StringPtr = ByteArray?
public typealias ConstStringPtr = ByteArray?

/**
 * Ordering outcome returned by CoreFoundation comparison callbacks.
 */
public enum class CFComparisonResult(
    public val value: CFIndex,
) {
    LessThan(-1),
    EqualTo(0),
    GreaterThan(1),
    ;

    public fun toOrdering(): Ordering =
        when (this) {
            LessThan -> Ordering.Less
            EqualTo -> Ordering.Equal
            GreaterThan -> Ordering.Greater
        }

    public companion object {
        public fun from(value: CFIndex): CFComparisonResult =
            when (value) {
                -1 -> LessThan
                0 -> EqualTo
                1 -> GreaterThan
                else -> throw IllegalArgumentException("Unknown CFComparisonResult value: $value")
            }

        public fun from(ordering: Ordering): CFComparisonResult =
            when (ordering) {
                Ordering.Less -> LessThan
                Ordering.Equal -> EqualTo
                Ordering.Greater -> GreaterThan
            }

        public fun fromValue(value: CFIndex): CFComparisonResult = from(value)
    }
}

public fun fromOrdering(value: CFComparisonResult): Ordering = value.toOrdering()

public typealias CFComparatorFunction = (val1: Any?, val2: Any?, context: Any?) -> CFComparisonResult

/** Constant used by CoreFoundation search functions to indicate a missing entry. */
public const val kCFNotFound: CFIndex = -1
public const val K_CF_NOT_FOUND: CFIndex = -1

/**
 * Half-open interval `[location, location + length)` into a CoreFoundation collection.
 */
public data class CFRange(
    public val location: CFIndex,
    public val length: CFIndex,
) {
    public fun clone(): CFRange = CFRange(location, length)

    public companion object {
        public fun init(location: CFIndex, length: CFIndex): CFRange = CFRange(location, length)

        public fun typeLayout(): TypeLayout<CFRange> =
            object : TypeLayout<CFRange> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 16L

                override fun readNative(addr: Long): CFRange =
                    CFRange(
                        PrimitiveLayouts.I64.readNative(addr).toInt(),
                        PrimitiveLayouts.I64.readNative(addr + 8L).toInt(),
                    )

                override fun writeNative(addr: Long, value: CFRange) {
                    PrimitiveLayouts.I64.writeNative(addr, value.location.toLong())
                    PrimitiveLayouts.I64.writeNative(addr + 8L, value.length.toLong())
                }

                override fun readBytes(buf: ByteArray, offset: Int): CFRange =
                    CFRange(
                        PrimitiveLayouts.I64.readBytes(buf, offset).toInt(),
                        PrimitiveLayouts.I64.readBytes(buf, offset + 8).toInt(),
                    )

                override fun writeBytes(buf: ByteArray, offset: Int, value: CFRange) {
                    PrimitiveLayouts.I64.writeBytes(buf, offset, value.location.toLong())
                    PrimitiveLayouts.I64.writeBytes(buf, offset + 8, value.length.toLong())
                }
            }
    }
}

public typealias CFAllocatorRetainCallBack = (info: Any?) -> Any?
public typealias CFAllocatorReleaseCallBack = (info: Any?) -> Unit
public typealias CFAllocatorCopyDescriptionCallBack = (info: Any?) -> Any?
public typealias CFAllocatorAllocateCallBack = (allocSize: CFIndex, hint: CFOptionFlags, info: Any?) -> Any?
public typealias CFAllocatorReallocateCallBack = (ptr: Any?, newsize: CFIndex, hint: CFOptionFlags, info: Any?) -> Any?
public typealias CFAllocatorDeallocateCallBack = (ptr: Any?, info: Any?) -> Unit
public typealias CFAllocatorPreferredSizeCallBack = (size: CFIndex, hint: CFOptionFlags, info: Any?) -> CFIndex

public data class CFAllocatorContext(
    public val version: CFIndex = 0,
    public val info: Any? = null,
    public val retain: CFAllocatorRetainCallBack? = null,
    public val release: CFAllocatorReleaseCallBack? = null,
    public val copyDescription: CFAllocatorCopyDescriptionCallBack? = null,
    public val allocate: CFAllocatorAllocateCallBack? = null,
    public val reallocate: CFAllocatorReallocateCallBack? = null,
    public val deallocate: CFAllocatorDeallocateCallBack? = null,
    public val preferredSize: CFAllocatorPreferredSizeCallBack? = null,
)

/**
 * Contract for CoreFoundation reference handles.
 */
public interface TCFTypeRef {
    public fun asVoidPtr(): Any?

    public companion object {
        public fun fromVoidPtr(ptr: Any?): Any? = ptr
    }
}

public fun ConstPtr.asVoidPtr(): ConstPtr = constPtrFromRustCast(this)

public fun tCFTypeRefFromVoidPtrConstPtrT(ptr: ConstPtr): ConstPtr = ConstPtr(ptr.rawAddress, ptr.rawMeta)

public fun MutPtr.asVoidPtr(): ConstPtr = constPtrFromRustCast(this).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }

public fun tCFTypeRefFromVoidPtrMutPtrT(ptr: ConstPtr): MutPtr = MutPtr(ptr.rawAddress, ptr.rawMeta)
