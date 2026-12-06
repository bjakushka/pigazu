package io.github.bjakushka.pigazu

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

/**
 * Started while the dark mode screen is, and does no work. If the process
 * dies with the panel off, `START_STICKY` makes the system restart the
 * service, and with it the process, where `PigazuApp` puts the panel back
 * on. Force stop and an update do not restart it.
 */
class PanelGuardService : Service() {

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent == null) {
            // A restart after the process died; the panel is already back on
            Log.i(TAG, "guard restarted")
            stopSelf()
            return START_NOT_STICKY
        }
        Log.i(TAG, "guard started")
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private companion object {
        const val TAG = "Pigazu"
    }
}
