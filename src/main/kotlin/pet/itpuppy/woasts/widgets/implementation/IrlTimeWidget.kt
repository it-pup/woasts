package pet.itpuppy.woasts.widgets.implementation

import net.minecraft.network.chat.MutableComponent
import pet.itpuppy.woasts.Woasts
import pet.itpuppy.woasts.config.sections.IrlTimeConfigSection
import pet.itpuppy.woasts.utils.ColorUtils
import pet.itpuppy.woasts.utils.FontUtils
import pet.itpuppy.woasts.widgets.Widget
import pet.itpuppy.woasts.widgets.Woast
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

@Woast
object IrlTimeWidget : Widget<IrlTimeConfigSection>(6) {
    private val dayColor = ColorUtils.hexToArgb("#FFEAA7FF")
    private val nightColor = ColorUtils.hexToArgb("#74B9FFFF")

    private var format = buildFormat()
    private var currentFlag = buildFlag()
        set(value) {
            if (value != currentFlag) {
                field = value
                format = buildFormat()
            }
        }

    override val config: IrlTimeConfigSection
        get() = Woasts.config.irlTimeConfig

    override fun getRenderColor(): Int {
        return if (ZonedDateTime.now().hour in 6..17) dayColor else nightColor
    }

    override fun getRenderIcon(): MutableComponent {
        return FontUtils.Icons.CLOCK.component
    }

    override fun getRenderValue(): String = buildString {
        currentFlag = buildFlag()
        append(ZonedDateTime.now().format(format))
        if (config.showLabel) append(" IRL")
    }

    private fun buildFlag(): Int {
        return (config.showLabel.toInt() shl 0) or
            (config.time24hFormat.toInt() shl 1) or
            (config.showSeconds.toInt() shl 2) or
            (config.showTimeZone.toInt() shl 3)
    }

    private fun Boolean.toInt() = if (this) 1 else 0

    private fun buildFormat(): DateTimeFormatter = DateTimeFormatter.ofPattern(buildString {
        if (config.time24hFormat) {
            append("HH:mm")
            if (config.showSeconds) append(":ss")
        } else {
            append("hh:mm")
            if (config.showSeconds) append(":ss")
            append("a")
        }

        if (config.showTimeZone) append(" z")
    })
}
