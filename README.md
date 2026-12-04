<!--
Human-facing overview of the Pigazu app repository: what the build machine
needs and the one-time setup of the TV.
-->
# Pigazu

Android TV app that keeps music playing with the TV panel powered off.

## Prerequisites

Install on the build machine (macOS, Homebrew):

- JDK 17: `brew install openjdk@17`. The formula is keg-only, so point
  `JAVA_HOME` at it:
  `/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home`
- Android SDK command-line tools:
  `brew install --cask android-commandlinetools`. The SDK root is
  `/opt/homebrew/share/android-commandlinetools`; set `ANDROID_HOME` to it
- SDK packages, after accepting the licenses with `sdkmanager --licenses`:
  `sdkmanager "platforms;android-36" "build-tools;36.0.0"`
- adb: `brew install --cask android-platform-tools`

Gradle is not installed separately: the project uses the Gradle wrapper.

## TV setup

The app needs two permissions that a normal install does not give. Set them
once per TV, after the first install.

1. Write system settings. Without it the app cannot power the panel off.
   Only adb can grant it:

   ```
   adb shell pm grant io.github.bjakushka.pigazu android.permission.WRITE_SECURE_SETTINGS
   ```

   Reinstalling with `adb install -r` keeps it.

2. Display over other apps. Without it a command sent over adb cannot open
   the dark mode screen while the app is closed; the launcher icon works
   anyway. Turn Pigazu on in the TV settings, in the "Allow display over
   other apps" list.

If Pigazu is missing from that list, or its switch has no effect, the app
may also be installed for a second user, such as a work profile, and the
list shows that copy. List the users and remove the copy from the other
one:

```
adb shell pm list users
adb shell pm uninstall --user <id> io.github.bjakushka.pigazu
```
