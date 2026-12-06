package pet.itpuppy.woasts.widgets.implementation

import net.minecraft.network.chat.MutableComponent
import pet.itpuppy.woasts.Woasts
import pet.itpuppy.woasts.config.sections.PingConfigSection
import pet.itpuppy.woasts.features.PingListener
import pet.itpuppy.woasts.helpers.McClient
import pet.itpuppy.woasts.utils.FontUtils
import pet.itpuppy.woasts.widgets.Widget
import pet.itpuppy.woasts.widgets.Woast

@Woast
object PingWidget : Widget<PingConfigSection>(0) {
    private const val SECOND: Int = 1000
    private var lastPingTime: Long = 0L
    private var lastPingValue: Long = 0L

    override val config: PingConfigSection
        get() = Woasts.config.pingConfig

    val isSinglePlayer: Boolean
        get() = /*? if >= 26.2 {*/!McClient.instance.isMultiplayerServer/*? } else*///McClient.instance.isSingleplayer

    override fun shouldRender(): Boolean {
        // If the option is disabled, we never check singleplayer
        // If its enabled, we check if the player is in singleplayer or not
        return !(config.hideInSingleplayer && isSinglePlayer)
    }

    override fun getRenderIcon(): MutableComponent = FontUtils.Icons.PING.component

    override fun getRenderValue(): String {
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastPingTime >= Woasts.config.pingConfig.updateTime * SECOND) {
            lastPingTime = currentTime
            lastPingValue = PingListener.getPing() ?: 0
        }

        return "${lastPingValue}ms"
    }

    override fun getRenderColor(): Int {
        val greenRange = Woasts.config.pingConfig.greenPingRange
        val yellowRange = greenRange + Woasts.config.pingConfig.yellowPingRange
        val orangeRange = yellowRange + Woasts.config.pingConfig.orangePingRange

        return when (lastPingValue) {
            0L -> Woasts.config.pingConfig.grayPingColor
            in 1L..greenRange -> Woasts.config.pingConfig.greenPingColor
            in greenRange + 1L..yellowRange -> Woasts.config.pingConfig.yellowPingColor
            in yellowRange + 1L..orangeRange -> Woasts.config.pingConfig.orangePingColor
            else -> Woasts.config.pingConfig.redPingColor
        }
    }
}
