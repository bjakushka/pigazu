package io.github.bjakushka.pigazu

import android.app.Activity
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.widget.TextView

/** The dark mode screen. For now it only shows the app name. */
class PanelOffActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(TAG, "onCreate")
        setContentView(
            TextView(this).apply {
                text = getString(R.string.app_name)
                textSize = 48f
                gravity = Gravity.CENTER
            },
        )
    }

    private companion object {
        const val TAG = "Pigazu"
    }
}
