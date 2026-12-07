package pet.itpuppy.woasts.config.sections

class WeatherConfigSection : WidgetConfigSection {

    override var isEnabled: Boolean = true
    override var showBackground: Boolean = true
    override var showIcon: Boolean = true

    var hideWhenClear: Boolean = true
}
