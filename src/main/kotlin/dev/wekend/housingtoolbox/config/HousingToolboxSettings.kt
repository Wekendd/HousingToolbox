package dev.wekend.housingtoolbox.config

import com.mojang.serialization.Codec
import dev.isxander.yacl3.config.v3.JsonFileCodecConfig
import dev.isxander.yacl3.config.v3.register
import dev.isxander.yacl3.config.v3.value
import net.fabricmc.loader.api.FabricLoader

    companion object {
        val CODEC: Codec<MenuSounds> = StringRepresentable.fromEnum(MenuSounds::values)
    }
}

object HousingToolboxSettings : JsonFileCodecConfig<HousingToolboxSettings>(
    FabricLoader.getInstance().configDir.resolve("housingtoolbox.json")
) {
    val anvilEnterConfirm by register<Boolean>(default = true, Codec.BOOL)
    val anvilEnterConfirmGlobal by register<Boolean>(default = false, Codec.BOOL)

    val signEnterConfirm by register<Boolean>(default = true, Codec.BOOL)

    val chatAutoOpen by register<Boolean>(default = true, Codec.BOOL)
    val chatIncludePrevious by register<Boolean>(default = true, Codec.BOOL)

    private val _firstLaunch by register<Boolean>(default = true, Codec.BOOL)

    /** True only for the very first launch after install. */
    var firstLaunch = false
        private set

    init {
        if (!loadFromFile()) saveToFile()

        if (_firstLaunch.value) {
            firstLaunch = true
            _firstLaunch.value = false
            saveToFile()
        }
    }
}