package pet.itpuppy.woasts.widgets.implementation

import net.minecraft.network.chat.MutableComponent
import pet.itpuppy.woasts.Woasts
import pet.itpuppy.woasts.config.sections.UsernameConfigSection
import pet.itpuppy.woasts.helpers.McClient
import pet.itpuppy.woasts.utils.FontUtils
import pet.itpuppy.woasts.widgets.Widget
import pet.itpuppy.woasts.widgets.Woast

@Woast
object UsernameWidget : Widget<UsernameConfigSection>() {
    override val config: UsernameConfigSection
        get() = Woasts.config.usernameConfig

    override fun getRenderIcon(): MutableComponent = FontUtils.Icons.SHINE.component

    override fun getRenderColor(): Int = config.color

    override fun getRenderValue(): String = McClient.player?.plainTextName ?: McClient.instance.gameProfile.name

}
