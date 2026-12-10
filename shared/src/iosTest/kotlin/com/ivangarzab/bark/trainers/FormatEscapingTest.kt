package com.ivangarzab.bark.trainers

import kotlin.test.Test
import kotlin.test.assertEquals

class FormatEscapingTest {

    @Test
    fun `escapeFormatSpecifiers should double every percent sign`() {
        assertEquals(
            "100%% done, url=https://x.io/a%%20b %%@ %%d",
            "100% done, url=https://x.io/a%20b %@ %d".escapeFormatSpecifiers()
        )
    }

    @Test
    fun `escapeFormatSpecifiers should leave messages without percent signs unchanged`() {
        assertEquals("Plain message", "Plain message".escapeFormatSpecifiers())
    }
}
