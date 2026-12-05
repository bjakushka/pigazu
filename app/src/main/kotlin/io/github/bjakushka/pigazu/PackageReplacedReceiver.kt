package io.github.bjakushka.pigazu

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

/**
 * Runs in the new version right after an update. An update kills the old
 * process without `onStop`, so the panel may still be off: put it back on.
 */
class PackageReplacedReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        Log.i(TAG, "package replaced")
        PanelPower.on(context.contentResolver)
    }

    private companion object {
        const val TAG = "Pigazu"
    }
}
