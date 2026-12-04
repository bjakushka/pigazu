package io.github.bjakushka.pigazu

/** The commands that drive the app, whatever sends them. */
enum class Command {
    ENTER_DARK_MODE,
    LEAVE_DARK_MODE,
}

/** Where a command came from; logged with every command. */
enum class CommandSource {
    REMOTE,
    ADB,
}
