package io.github.bjakushka.pigazu

import android.content.Context
import android.content.Intent
import android.util.Log

/**
 * The one place that runs commands. The dark mode is "the screen is
 * visible": the screen registers itself in [screen] while it is started.
 */
object CommandDispatcher {

    private const val TAG = "Pigazu"

    /** The dark mode screen while it is visible, otherwise null. */
    var screen: PanelOffActivity? = null

    fun dispatch(context: Context, command: Command, source: CommandSource) {
        Log.i(TAG, "command $command from $source")
        when (command) {
            Command.ENTER_DARK_MODE -> enter(context)
            Command.LEAVE_DARK_MODE -> leave()
        }
    }

    private fun enter(context: Context) {
        if (screen != null) {
            // In front already; the power button may have turned the panel on
            PanelPower.off(context.contentResolver)
            return
        }
        context.startActivity(
            Intent(context, PanelOffActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
        )
    }

    private fun leave() {
        val visible = screen
        if (visible == null) {
            Log.i(TAG, "leave ignored: the screen is not visible")
            return
        }
        // The screen's onStop powers the panel back on
        visible.finish()
    }
}
