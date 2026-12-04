package io.github.bjakushka.pigazu

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

/**
 * Commands sent as an adb broadcast. The manifest lets only senders holding
 * DUMP, such as adb shell, reach it:
 * `adb shell am broadcast -n io.github.bjakushka.pigazu/.CommandReceiver -a <action>`
 */
class CommandReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val command = when (intent.action) {
            ACTION_ENTER -> Command.ENTER_DARK_MODE
            ACTION_LEAVE -> Command.LEAVE_DARK_MODE
            else -> {
                Log.w(TAG, "unknown action ${intent.action}")
                return
            }
        }
        CommandDispatcher.dispatch(context, command, CommandSource.ADB)
    }

    private companion object {
        const val TAG = "Pigazu"
        const val ACTION_ENTER = "io.github.bjakushka.pigazu.ENTER_DARK_MODE"
        const val ACTION_LEAVE = "io.github.bjakushka.pigazu.LEAVE_DARK_MODE"
    }
}
