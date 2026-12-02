package com.ibrahim.glassfinder

import org.junit.Assert.assertEquals
import org.junit.Test

class GlassesCatalogTest {

    @Test
    fun fingerprintIsHexSha256() {
        // Known SHA-256 of "abc" (FIPS 180-2 test vector), same check as iOS
        assertEquals(
            "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
            GlassesCatalog.fingerprint("abc".toByteArray()),
        )
    }
}
