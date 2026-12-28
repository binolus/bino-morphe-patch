package app.warunglife.patches.shared

import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_WARUNGLIFE = Compatibility(
        name = "Warung Life Simulator",
        packageName = "com.neopawstudio.warunglife",
        signatures = setOf("1b43a19a74aafa9326fe0e579844cceb23c3ae50cf1b058e8bc21e879a9cb15a"),
        appIconColor = 0x795548,
        targets = listOf(
            AppTarget(version = "2.0", versionCode = 68),
        )
    )
}
