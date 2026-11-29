// port-lint: tests url.rs
package io.github.kotlinmania.corefoundationsys.url

import kotlin.test.Test
import kotlin.test.assertEquals

class UrlsTest {
    @Test
    fun canSeeExcludedFromBackupKey() {
        val key = kCFURLIsExcludedFromBackupKey
        assertEquals("NSURLIsExcludedFromBackupKey", key)
    }
}
