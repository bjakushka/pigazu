package io.github.bjakushka.pigazu

import android.app.Activity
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
        PanelPower.off(contentResolver)
    }

    override fun onStop() {
        Log.i(TAG, "onStop")
        PanelPower.on(contentResolver)
        super.onStop()
    }

    /** Logs every key the screen receives; handling stays the default. */
    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        Log.i(
            TAG,
            "key ${KeyEvent.keyCodeToString(event.keyCode)} " +
                "action=${event.action} repeat=${event.repeatCount}",
        )
        return super.dispatchKeyEvent(event)
    }

    private companion object {
        const val TAG = "Pigazu"
    }
}
