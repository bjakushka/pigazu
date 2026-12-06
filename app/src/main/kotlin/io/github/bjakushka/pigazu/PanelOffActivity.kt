package io.github.bjakushka.pigazu

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.KeyEvent
import android.widget.TextView

/** The dark mode screen: the panel is off while the screen is visible. */
class PanelOffActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(TAG, "onCreate")
        setContentView(
            TextView(this).apply {
                text = getString(R.string.app_name)
                textSize = 48f
                gravity = Gravity.CENTER
                // Same as FLAG_KEEP_SCREEN_ON: keeps the screensaver away
                keepScreenOn = true
            },
        )
    }

    override fun onStart() {
        super.onStart()
        Log.i(TAG, "onStart")
        CommandDispatcher.screen = this
        startService(Intent(this, PanelGuardService::class.java))
        PanelPower.off(contentResolver)
    }

    override fun onStop() {
        Log.i(TAG, "onStop")
        CommandDispatcher.screen = null
        PanelPower.on(contentResolver)
        stopService(Intent(this, PanelGuardService::class.java))
        super.onStop()
    }

    /**
     * Only logs that the user left the screen, by Home for example. The key
     * is restored in `onStop`, which runs on every exit.
     */
    override fun onUserLeaveHint() {
        super.onUserLeaveHint()
        Log.i(TAG, "onUserLeaveHint")
    }

    /**
     * Logs every key the screen receives. Back becomes the leave command on
     * release; its press is consumed too, so the release does not reach the
     * launcher. Other keys keep the default handling.
     */
    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        Log.i(
            TAG,
            "key ${KeyEvent.keyCodeToString(event.keyCode)} " +
                "action=${event.action} repeat=${event.repeatCount}",
        )
        if (event.keyCode == KeyEvent.KEYCODE_BACK) {
            if (event.action == KeyEvent.ACTION_UP) {
                CommandDispatcher.dispatch(
                    this,
                    Command.LEAVE_DARK_MODE,
                    CommandSource.REMOTE,
                )
            }
            return true
        }
        return super.dispatchKeyEvent(event)
    }

    private companion object {
        const val TAG = "Pigazu"
    }
}
