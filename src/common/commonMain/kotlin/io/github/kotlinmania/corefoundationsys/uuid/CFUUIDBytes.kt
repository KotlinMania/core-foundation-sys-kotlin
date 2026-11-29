package io.github.kotlinmania.corefoundationsys.uuid

import io.github.kotlinmania.corefoundationsys.base.CFTypeID
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.ptr.writeBytes

/**
 * 128-bit CoreFoundation UUID value represented as 16 individual bytes.
 */
public data class CFUUIDBytes(
    public val byte0: UByte = 0u,
    public val byte1: UByte = 0u,
    public val byte2: UByte = 0u,
    public val byte3: UByte = 0u,
    public val byte4: UByte = 0u,
    public val byte5: UByte = 0u,
    public val byte6: UByte = 0u,
    public val byte7: UByte = 0u,
    public val byte8: UByte = 0u,
    public val byte9: UByte = 0u,
    public val byte10: UByte = 0u,
    public val byte11: UByte = 0u,
    public val byte12: UByte = 0u,
    public val byte13: UByte = 0u,
    public val byte14: UByte = 0u,
    public val byte15: UByte = 0u,
) {
    public fun clone(): CFUUIDBytes =
        CFUUIDBytes(
            byte0,
            byte1,
            byte2,
            byte3,
            byte4,
            byte5,
            byte6,
            byte7,
            byte8,
            byte9,
            byte10,
            byte11,
            byte12,
            byte13,
            byte14,
            byte15,
        )

    /**
     * Convert this 16-byte structure into a Kotlin [ByteArray].
     */
    public fun toByteArray(): ByteArray =
        byteArrayOf(
            byte0.toByte(),
            byte1.toByte(),
            byte2.toByte(),
            byte3.toByte(),
            byte4.toByte(),
            byte5.toByte(),
            byte6.toByte(),
            byte7.toByte(),
            byte8.toByte(),
            byte9.toByte(),
            byte10.toByte(),
            byte11.toByte(),
            byte12.toByte(),
            byte13.toByte(),
            byte14.toByte(),
            byte15.toByte(),
        )

    public companion object {
        /**
         * Construct a [CFUUIDBytes] instance from a 16-byte [ByteArray].
         */
        public fun fromByteArray(bytes: ByteArray): CFUUIDBytes {
            require(bytes.size == 16) { "CFUUIDBytes requires exactly 16 bytes, received ${bytes.size}" }
            return CFUUIDBytes(
                byte0 = bytes[0].toUByte(),
                byte1 = bytes[1].toUByte(),
                byte2 = bytes[2].toUByte(),
                byte3 = bytes[3].toUByte(),
                byte4 = bytes[4].toUByte(),
                byte5 = bytes[5].toUByte(),
                byte6 = bytes[6].toUByte(),
                byte7 = bytes[7].toUByte(),
                byte8 = bytes[8].toUByte(),
                byte9 = bytes[9].toUByte(),
                byte10 = bytes[10].toUByte(),
                byte11 = bytes[11].toUByte(),
                byte12 = bytes[12].toUByte(),
                byte13 = bytes[13].toUByte(),
                byte14 = bytes[14].toUByte(),
                byte15 = bytes[15].toUByte(),
            )
        }

        public fun typeLayout(): TypeLayout<CFUUIDBytes> =
            object : TypeLayout<CFUUIDBytes> {
                override val alignBytes: Long = 1L
                override val sizeBytes: Long = 16L

                override fun readNative(addr: Long): CFUUIDBytes =
                    CFUUIDBytes(
                        PrimitiveLayouts.U8.readNative(addr),
                        PrimitiveLayouts.U8.readNative(addr + 1L),
                        PrimitiveLayouts.U8.readNative(addr + 2L),
                        PrimitiveLayouts.U8.readNative(addr + 3L),
                        PrimitiveLayouts.U8.readNative(addr + 4L),
                        PrimitiveLayouts.U8.readNative(addr + 5L),
                        PrimitiveLayouts.U8.readNative(addr + 6L),
                        PrimitiveLayouts.U8.readNative(addr + 7L),
                        PrimitiveLayouts.U8.readNative(addr + 8L),
                        PrimitiveLayouts.U8.readNative(addr + 9L),
                        PrimitiveLayouts.U8.readNative(addr + 10L),
                        PrimitiveLayouts.U8.readNative(addr + 11L),
                        PrimitiveLayouts.U8.readNative(addr + 12L),
                        PrimitiveLayouts.U8.readNative(addr + 13L),
                        PrimitiveLayouts.U8.readNative(addr + 14L),
                        PrimitiveLayouts.U8.readNative(addr + 15L),
                    )

                override fun writeNative(addr: Long, value: CFUUIDBytes) {
                    PrimitiveLayouts.U8.writeNative(addr, value.byte0)
                    PrimitiveLayouts.U8.writeNative(addr + 1L, value.byte1)
                    PrimitiveLayouts.U8.writeNative(addr + 2L, value.byte2)
                    PrimitiveLayouts.U8.writeNative(addr + 3L, value.byte3)
                    PrimitiveLayouts.U8.writeNative(addr + 4L, value.byte4)
                    PrimitiveLayouts.U8.writeNative(addr + 5L, value.byte5)
                    PrimitiveLayouts.U8.writeNative(addr + 6L, value.byte6)
                    PrimitiveLayouts.U8.writeNative(addr + 7L, value.byte7)
                    PrimitiveLayouts.U8.writeNative(addr + 8L, value.byte8)
                    PrimitiveLayouts.U8.writeNative(addr + 9L, value.byte9)
                    PrimitiveLayouts.U8.writeNative(addr + 10L, value.byte10)
                    PrimitiveLayouts.U8.writeNative(addr + 11L, value.byte11)
                    PrimitiveLayouts.U8.writeNative(addr + 12L, value.byte12)
                    PrimitiveLayouts.U8.writeNative(addr + 13L, value.byte13)
                    PrimitiveLayouts.U8.writeNative(addr + 14L, value.byte14)
                    PrimitiveLayouts.U8.writeNative(addr + 15L, value.byte15)
                }

                override fun readBytes(buf: ByteArray, offset: Int): CFUUIDBytes =
                    CFUUIDBytes(
                        PrimitiveLayouts.U8.readBytes(buf, offset),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 1),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 2),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 3),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 4),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 5),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 6),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 7),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 8),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 9),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 10),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 11),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 12),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 13),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 14),
                        PrimitiveLayouts.U8.readBytes(buf, offset + 15),
                    )

                override fun writeBytes(buf: ByteArray, offset: Int, value: CFUUIDBytes) {
                    PrimitiveLayouts.U8.writeBytes(buf, offset, value.byte0)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 1, value.byte1)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 2, value.byte2)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 3, value.byte3)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 4, value.byte4)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 5, value.byte5)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 6, value.byte6)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 7, value.byte7)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 8, value.byte8)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 9, value.byte9)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 10, value.byte10)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 11, value.byte11)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 12, value.byte12)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 13, value.byte13)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 14, value.byte14)
                    PrimitiveLayouts.U8.writeBytes(buf, offset + 15, value.byte15)
                }
            }
    }
}

public object CFUUID {
    public const val TYPE_ID: CFTypeID = 30L

    public fun getTypeID(): CFTypeID = TYPE_ID
}
