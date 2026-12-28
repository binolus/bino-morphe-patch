/*
 * Copyright 2026 amfakh
 * SPDX-License-Identifier: GPL-3.0-only
 */

package app.warunglife.patches.mods

import app.morphe.patcher.patch.intOption
import app.morphe.patcher.patch.rawResourcePatch
import app.warunglife.patches.shared.Constants.COMPATIBILITY_WARUNGLIFE
import app.warunglife.patches.shared.editGameScript
import app.warunglife.patches.shared.gameScriptPatch

@Suppress("unused")
val warungLifeLegendaryFishPatch = rawResourcePatch(
    name = "Legendary fish chance",
    description = "Makes the legendary fish (Ikan dewa) bite more often than the usual 0.6% of catches.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_WARUNGLIFE)
    category("Mods")
    dependsOn(gameScriptPatch)

    val chance = intOption(
        key = "chance",
        default = 75,
        title = "Chance (%)",
        description = "The chance in percent (1-100) that a fish that bites is the legendary fish. The game's own " +
            "chance is 0.6%.",
        required = true,
    ) { value -> value != null && value in 1..100 }

    execute {
        editGameScript { script -> script.setLegendaryChance(chance.value!!) }
    }
}
