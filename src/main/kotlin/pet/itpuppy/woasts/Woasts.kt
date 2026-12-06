package pet.itpuppy.woasts

import pet.itpuppy.woasts.commands.ConfigCommand
import pet.itpuppy.woasts.config.Config
import pet.itpuppy.woasts.widgets.WidgetRenderer
import me.shedaniel.autoconfig.AutoConfig
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer
import net.fabricmc.api.ClientModInitializer
import net.minecraft.resources.Identifier
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object Woasts : ClientModInitializer {
    const val MOD_ID: String = "woasts"
    val LOGGER: Logger = LoggerFactory.getLogger(MOD_ID)

    lateinit var config: Config

    override fun onInitializeClient() {
        AutoConfig.register(Config::class.java, ::GsonConfigSerializer)
        config = AutoConfig.getConfigHolder(Config::class.java).config

        WidgetRenderer.register()
        ConfigCommand.register()

        LOGGER.info("Woof!")
    }

    fun id(path: String): Identifier = Identifier.fromNamespaceAndPath(MOD_ID, path)
}
