package io.github.bjakushka.pigazu

import android.content.ContentResolver
import android.provider.Settings
import android.util.Log

/**
 * The only place that writes the vendor key `global power_picture_off`:
 * `0` powers the panel off, `1` powers it on. Needs WRITE_SECURE_SETTINGS,
 * granted once over adb.
 */
object PanelPower {

    private const val KEY = "power_picture_off"
    private const val TAG = "Pigazu"

    /** Writes `1` first to guard against a stale `0`, then `0`. */
    fun off(resolver: ContentResolver) {
        write(resolver, "1")
        write(resolver, "0")
    }

    fun on(resolver: ContentResolver) {
        write(resolver, "1")
    }

    private fun write(resolver: ContentResolver, value: String) {
        try {
            Settings.Global.putString(resolver, KEY, value)
            Log.i(TAG, "$KEY = $value")
        } catch (e: SecurityException) {
            Log.e(TAG, "cannot write $KEY = $value", e)
        }
    }
}
