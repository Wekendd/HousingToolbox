package dev.wekend.housingtoolbox.config

import com.mojang.serialization.Codec
import dev.isxander.yacl3.api.NameableEnum
import dev.isxander.yacl3.config.v3.JsonFileCodecConfig
import dev.isxander.yacl3.config.v3.register
import dev.isxander.yacl3.config.v3.value
import net.fabricmc.loader.api.FabricLoader
import net.minecraft.network.chat.Component
import net.minecraft.util.StringRepresentable

enum class MenuSounds(private val id: String) : StringRepresentable, NameableEnum {
    DEFAULT("default"),
    SOFTER("softer"),
    MUTED("muted");

    override fun getSerializedName() = id

    // NameableEnum: the label shown in the GUI
    override fun getDisplayName(): Component =
        Component.translatable("yacl3.config.housingtoolbox.enum.menuSounds.$id")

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

    val menuSounds by register<MenuSounds>(default = MenuSounds.DEFAULT, MenuSounds.CODEC)

    val protoolsClickAir by register<Boolean>(default = true, Codec.BOOL)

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