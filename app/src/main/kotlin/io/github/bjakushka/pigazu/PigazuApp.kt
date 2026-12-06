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
        installCrashHandler()
    }

    /**
     * On an uncaught exception in any thread, puts the panel back on before
     * the process dies, then hands the exception to the previous handler,
     * which kills the process as usual. The system logs the stack trace
     * before this handler runs.
     */
    private fun installCrashHandler() {
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, e ->
            Log.e(TAG, "uncaught exception in ${thread.name}: $e")
            try {
                PanelPower.on(contentResolver)
            } finally {
                previous?.uncaughtException(thread, e)
            }
        }
    }

    private companion object {
        const val TAG = "Pigazu"
    }
}
