package com.ibrahim.glassfinder

import java.security.MessageDigest

/** Helpers for the glasses catalog; same behaviour as the iOS GlassesAPI. */
object GlassesCatalog {

    /** Hex SHA-256 of the data, used to tell whether a downloaded catalog changed. */
    fun fingerprint(data: ByteArray): String =
        MessageDigest.getInstance("SHA-256").digest(data).joinToString("") { "%02x".format(it) }
}
