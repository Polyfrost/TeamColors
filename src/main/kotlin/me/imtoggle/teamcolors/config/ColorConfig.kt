package me.imtoggle.teamcolors.config

import org.polyfrost.compose.render.PolyColor
import org.polyfrost.oneconfig.api.config.v1.annotations.Checkbox
import org.polyfrost.oneconfig.api.config.v1.annotations.Color

class ColorConfig(val vanillaColor: Int) {

    @Checkbox(
        title = "teamcolors.config.override_global"
    )
    var overrideGlobal = false

    @Color(
        title = "teamcolors.config.color",
        alpha = false
    )
    var color = PolyColor(vanillaColor)

}