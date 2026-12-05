package io.github.bjakushka.pigazu

import android.app.Application
import android.util.Log

/**
 * Runs once when the app process starts. No dark mode screen exists yet, so
 * a `0` in the key can only be left by a process that died without `onStop`:
 * put the panel back on.
 */
class PigazuApp : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.i(TAG, "process start")
        PanelPower.on(contentResolver)
    }

    private companion object {
        const val TAG = "Pigazu"
    }
}
