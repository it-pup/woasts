package pet.itpuppy.woasts.config.sections

import me.shedaniel.autoconfig.annotation.ConfigEntry
import pet.itpuppy.woasts.utils.ColorUtils

class UsernameConfigSection : WidgetConfigSection {

    override var isEnabled: Boolean = true
    override var showBackground: Boolean = true
    override var showIcon: Boolean = true

    @ConfigEntry.ColorPicker(allowAlpha = true)
    var color: Int = ColorUtils.Catppuccin.BRIGHT_YELLOW.hex
}
