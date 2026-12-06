package pet.itpuppy.woasts.widgets.implementation

import net.minecraft.network.chat.MutableComponent
import pet.itpuppy.woasts.Woasts
import pet.itpuppy.woasts.config.sections.FPSConfigSection
import pet.itpuppy.woasts.helpers.McClient
import pet.itpuppy.woasts.utils.FontUtils
import pet.itpuppy.woasts.widgets.Widget
import pet.itpuppy.woasts.widgets.Woast

@Woast
object FPSWidget : Widget<FPSConfigSection>(1) {
    override val config: FPSConfigSection
        get() = Woasts.config.fpsConfig

    override fun getRenderColor(): Int {
        return when (McClient.instance.fps) {
            in 0..<Woasts.config.fpsConfig.optimalFps -> Woasts.config.fpsConfig.yellowFpsColor
            else -> Woasts.config.fpsConfig.greenFpsColor
        }
    }

    override fun getRenderIcon(): MutableComponent {
        return FontUtils.Icons.FPS.component
    }

    override fun getRenderValue(): String {
        return "${McClient.instance.fps} FPS"
    }
}
