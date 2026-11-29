#if canImport(Testing)
import Testing
import CoreFoundationSys

@Suite("CoreFoundationSys Swift Export Suite")
struct SmokeTests {
    @Test("System timezone round trip")
    func systemTimeZoneRoundTrip() {
        CoreFoundationSys.cfTimeZoneResetSystem()
        let tz = CoreFoundationSys.cfTimeZoneCopySystem()
        #expect(tz != nil)
        defer {
            if let tz = tz {
                CoreFoundationSys.cfRelease(ref: tz)
            }
        }
        let name = CoreFoundationSys.cfTimeZoneGetName(tz: tz!)
        #expect(name != nil)
        let asString = CoreFoundationSys.cfStringGetCStringPtr(
            string: name!,
            encoding: string.kCFStringEncodingUTF8
        )
        #expect(asString != nil)
        #expect(!asString!.isEmpty)

        let length = CoreFoundationSys.cfStringGetLength(string: name!)
        #expect(length > 0)
    }

    @Test("CFRange and CFComparisonResult behavioral values")
    func cfRangeAndComparisonResult() {
        let range = base.CFRange(location: 12, length: 34)
        #expect(range.location == 12)
        #expect(range.length == 34)
        let cloned = range.clone()
        #expect(cloned.location == 12)
        #expect(cloned.length == 34)
        #expect(base.kCFNotFound == -1)
        #expect(base.CFComparisonResult.LessThan.value == -1)
        #expect(base.CFComparisonResult.EqualTo.value == 0)
        #expect(base.CFComparisonResult.GreaterThan.value == 1)
    }

    @Test("CFUUIDBytes construction and cloning")
    func cfUuidBytesRoundTrip() {
        let uuidBytes = uuid.CFUUIDBytes(
            byte0: 1,
            byte1: 2,
            byte2: 3,
            byte3: 4,
            byte4: 5,
            byte5: 6,
            byte6: 7,
            byte7: 8,
            byte8: 9,
            byte9: 10,
            byte10: 11,
            byte11: 12,
            byte12: 13,
            byte13: 14,
            byte14: 15,
            byte15: 16
        )
        #expect(uuidBytes.byte0 == 1)
        #expect(uuidBytes.byte15 == 16)
        let copy = uuidBytes.clone()
        #expect(copy.byte0 == 1)
        #expect(copy.byte15 == 16)
    }

    @Test("CoreFoundation boolean and UUID native bindings")
    func nativeCoreFoundationBindings() {
        #expect(number.cFBooleanGetValue(boolean: number.K_CF_BOOLEAN_TRUE) == 1)
        #expect(number.cFBooleanGetValue(boolean: number.K_CF_BOOLEAN_FALSE) == 0)
        #expect(base.cFEqual(cf1: number.K_CF_BOOLEAN_TRUE, cf2: number.K_CF_BOOLEAN_TRUE) == 1)
        #expect(base.cFEqual(cf1: number.K_CF_BOOLEAN_TRUE, cf2: number.K_CF_BOOLEAN_FALSE) == 0)

        let expected = uuid.CFUUIDBytes(
            byte0: 0xAA,
            byte1: 0xBB,
            byte2: 0xCC,
            byte3: 0xDD,
            byte4: 0x11,
            byte5: 0x22,
            byte6: 0x33,
            byte7: 0x44,
            byte8: 0x55,
            byte9: 0x66,
            byte10: 0x77,
            byte11: 0x88,
            byte12: 0x99,
            byte13: 0x00,
            byte14: 0xEE,
            byte15: 0xFF
        )
        let uuidRef = uuid.cFUUIDCreateFromUUIDBytes(
            allocator: base.cFAllocatorGetDefault(),
            bytes: expected
        )
        defer {
            base.cFRelease(cf: uuidRef)
        }
        let actual = uuid.cFUUIDGetUUIDBytes(uuid: uuidRef)
        #expect(actual.byte0 == 0xAA)
        #expect(actual.byte15 == 0xFF)
    }
}
#elseif canImport(XCTest)
import XCTest
import CoreFoundationSys

final class SmokeTests: XCTestCase {
    func testSystemTimeZoneRoundTrip() throws {
        CoreFoundationSys.cfTimeZoneResetSystem()
        let tz = CoreFoundationSys.cfTimeZoneCopySystem()
        XCTAssertNotNil(tz)
        defer { CoreFoundationSys.cfRelease(ref: tz!) }
        let name = CoreFoundationSys.cfTimeZoneGetName(tz: tz!)
        XCTAssertNotNil(name)
        let asString = CoreFoundationSys.cfStringGetCStringPtr(
            string: name!,
            encoding: string.kCFStringEncodingUTF8
        )
        XCTAssertNotNil(asString)
        XCTAssertFalse(asString!.isEmpty)
        XCTAssertGreaterThan(CoreFoundationSys.cfStringGetLength(string: name!), 0)
    }
}
#endif
