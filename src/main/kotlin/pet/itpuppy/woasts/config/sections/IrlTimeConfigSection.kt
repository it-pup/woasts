package pet.itpuppy.woasts.config.sections

class IrlTimeConfigSection : WidgetConfigSection {

    override var isEnabled: Boolean = true
    override var showBackground: Boolean = true
    override var showIcon: Boolean = true

    var showLabel: Boolean = true

    var time24hFormat: Boolean = true

    var showSeconds: Boolean = false

    var showTimeZone: Boolean = false
}
