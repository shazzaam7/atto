package app.atto.patches.misc.debugging

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml

/**
 * Makes the patched app debuggable so Android Studio can attach to its process.
 *
 * This is intentionally disabled by default: debuggable apps can run slower and some apps
 * behave differently when debugging is enabled.
 */
@Suppress("unused")
val enableAndroidDebuggingPatch = patch(
    name = "Enable Android debugging",
    description = "Makes the patched app debuggable so a debugger can attach. Leave this disabled for normal use.",
    default = false,
) {
    execute {
        resourceXml("AndroidManifest.xml").use { manifest ->
            // Set the application as debuggable.
            manifest.elements("application").first().setAttribute("android:debuggable", "true")
        }
    }
}
