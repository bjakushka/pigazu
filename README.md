<!--
Human-facing overview of the Pigazu app repository. For now it only lists
what the build machine needs.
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
