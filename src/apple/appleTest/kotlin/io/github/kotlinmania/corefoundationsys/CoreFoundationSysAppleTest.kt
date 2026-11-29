package io.github.kotlinmania.corefoundationsys

import io.github.kotlinmania.corefoundationsys.base.CFRange
import io.github.kotlinmania.corefoundationsys.base.K_CF_ALLOCATOR_DEFAULT
import io.github.kotlinmania.corefoundationsys.base.K_CF_NULL
import io.github.kotlinmania.corefoundationsys.base.cFAllocatorGetDefault
import io.github.kotlinmania.corefoundationsys.base.cFEqual
import io.github.kotlinmania.corefoundationsys.base.cFGetTypeID
import io.github.kotlinmania.corefoundationsys.base.cFNullGetTypeID
import io.github.kotlinmania.corefoundationsys.base.cFRelease
import io.github.kotlinmania.corefoundationsys.number.K_CF_BOOLEAN_FALSE
import io.github.kotlinmania.corefoundationsys.number.K_CF_BOOLEAN_TRUE
import io.github.kotlinmania.corefoundationsys.number.cFBooleanGetTypeID
import io.github.kotlinmania.corefoundationsys.number.cFBooleanGetValue
import io.github.kotlinmania.corefoundationsys.string.kCFStringEncodingUTF8
import io.github.kotlinmania.corefoundationsys.timezone.cFTimeZoneCopySystem
import io.github.kotlinmania.corefoundationsys.timezone.cFTimeZoneGetName
import io.github.kotlinmania.corefoundationsys.timezone.cFTimeZoneGetTypeID
import io.github.kotlinmania.corefoundationsys.uuid.CFUUIDBytes
import io.github.kotlinmania.corefoundationsys.uuid.cFUUIDCreateFromUUIDBytes
import io.github.kotlinmania.corefoundationsys.uuid.cFUUIDGetTypeID
import io.github.kotlinmania.corefoundationsys.uuid.cFUUIDGetUUIDBytes
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class CoreFoundationSysAppleTest {
    @Test
    fun systemTimeZoneNameRoundTrip() {
        cfTimeZoneResetSystem()
        val tz = cfTimeZoneCopySystem()
        assertNotNull(tz)
        try {
            val name = cfTimeZoneGetName(tz)
            assertNotNull(name)

            val asString = cfStringGetCStringPtr(name, kCFStringEncodingUTF8)
            assertNotNull(asString)
            assertFalse(asString.isEmpty())

            val length = cfStringGetLength(name)
            assertTrue(length > 0)
            assertTrue(length <= 64, "IANA names should not exceed 64 chars, got $length")
        } finally {
            cfRelease(tz)
        }
    }

    @Test
    fun stringGetBytesCopiesAsciiName() {
        cfTimeZoneResetSystem()
        val tz = cfTimeZoneCopySystem()
        assertNotNull(tz)
        try {
            val name = cfTimeZoneGetName(tz)
            assertNotNull(name)

            val length = cfStringGetLength(name)
            val buf = ByteArray(64)
            val converted =
                cfStringGetBytes(
                    string = name,
                    range = CFRange(0, length),
                    encoding = kCFStringEncodingUTF8,
                    lossByte = 0u,
                    isExternalRepresentation = false,
                    buf = buf,
                    maxBufLen = buf.size,
                )
            assertEquals(length, converted)
        } finally {
            cfRelease(tz)
        }
    }

    @Test
    fun constPtrCoreFoundationBindingsRoundTrip() {
        assertNotEquals(0L, K_CF_NULL.rawAddress)
        assertEquals(cFNullGetTypeID(), cFGetTypeID(K_CF_NULL))

        assertEquals(1u.toUByte(), cFBooleanGetValue(K_CF_BOOLEAN_TRUE))
        assertEquals(0u.toUByte(), cFBooleanGetValue(K_CF_BOOLEAN_FALSE))
        assertEquals(cFBooleanGetTypeID(), cFGetTypeID(K_CF_BOOLEAN_TRUE))
        assertEquals(1u.toUByte(), cFEqual(K_CF_BOOLEAN_TRUE, K_CF_BOOLEAN_TRUE))
        assertEquals(0u.toUByte(), cFEqual(K_CF_BOOLEAN_TRUE, K_CF_BOOLEAN_FALSE))

        val inputBytes =
            CFUUIDBytes(
                0x10u,
                0x20u,
                0x30u,
                0x40u,
                0x50u,
                0x60u,
                0x70u,
                0x80u,
                0x90u,
                0xA0u,
                0xB0u,
                0xC0u,
                0xD0u,
                0xE0u,
                0xF0u,
                0x01u,
            )
        val uuidPtr = cFUUIDCreateFromUUIDBytes(cFAllocatorGetDefault(), inputBytes)
        assertNotEquals(0L, uuidPtr.rawAddress)
        try {
            assertEquals(cFUUIDGetTypeID(), cFGetTypeID(uuidPtr))
            assertEquals(inputBytes, cFUUIDGetUUIDBytes(uuidPtr))
        } finally {
            cFRelease(uuidPtr)
        }

        val tzPtr = cFTimeZoneCopySystem()
        assertNotEquals(0L, tzPtr.rawAddress)
        try {
            assertEquals(cFTimeZoneGetTypeID(), cFGetTypeID(tzPtr))
            assertNotEquals(0L, cFTimeZoneGetName(tzPtr).rawAddress)
        } finally {
            cFRelease(tzPtr)
        }
        assertEquals(0L, K_CF_ALLOCATOR_DEFAULT.rawAddress)
    }
}
