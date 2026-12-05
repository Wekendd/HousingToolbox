package dev.wekend.housingtoolbox.keybind

import com.mojang.blaze3d.platform.InputConstants
import de.siphalor.amecs.key_modifiers.api.AmecsKeyModifierCombination
import dev.wekend.housingtoolbox.HousingToolbox.MC
import dev.wekend.housingtoolbox.keybind.KeyBindings.KeySpec
import dev.wekend.housingtoolbox.util.currentScreen
import net.minecraft.client.gui.screens.inventory.ContainerScreen
import net.minecraft.client.resources.sounds.SimpleSoundInstance
import net.minecraft.sounds.SoundEvents

object CommandShortcuts {

    private fun runIfNoScreenOrContainer(callback: () -> Unit): Boolean {
        val s = MC.currentScreen

        if (s == null || s is ContainerScreen) {
            callback()
            return true
        }
        return false
    }

    private fun runIfNoScreen(callback: () -> Unit): Boolean {
        val s = MC.currentScreen

        if (s == null) {
            callback()
            return true
        }
        return false
    }

    fun init() {
        KeyBindings.registerAll(
            listOf(
                KeySpec(
                    id = "menu",
                    key = InputConstants.UNKNOWN.value,
                    onPress = { runIfNoScreenOrContainer { MC.connection?.sendCommand("menu") } }
                ),
                KeySpec(
                    id = "functions",
                    key = InputConstants.UNKNOWN.value,
                    onPress = { runIfNoScreenOrContainer { MC.connection?.sendCommand("functions") } }
                ),
                KeySpec(
                    id = "events",
                    key = InputConstants.UNKNOWN.value,
                    onPress = { runIfNoScreenOrContainer { MC.connection?.sendCommand("events") } }
                ),
                KeySpec(
                    id = "protool-pos1",
                    key = InputConstants.KEY_1,
                    modifiers = AmecsKeyModifierCombination(false, true, false),
                    onPress = { runIfNoScreen {
                        MC.connection?.sendCommand("pos1")
                        MC.soundManager.play(
                            SimpleSoundInstance.forUI(SoundEvents.ARROW_HIT_PLAYER, 0.1904762f, 0.2f)
                        )
                    } }
                ),
                KeySpec(
                    id = "protool-pos2",
                    key = InputConstants.KEY_2,
                    modifiers = AmecsKeyModifierCombination(false, true, false),
                    onPress = { runIfNoScreen {
                        MC.connection?.sendCommand("pos2")
                        MC.soundManager.play(
                            SimpleSoundInstance.forUI(SoundEvents.ARROW_HIT_PLAYER, 0.1904762f, 0.2f)
                        )
                    } }
                ),
                KeySpec(
                    id = "protool-desel",
                    key = InputConstants.KEY_0,
                    modifiers = AmecsKeyModifierCombination(false, true, false),
                    onPress = { runIfNoScreen { MC.connection?.sendCommand("desel") } }
                ),
                KeySpec(
                    id = "protool-copy",
                    key = InputConstants.KEY_C,
                    modifiers = AmecsKeyModifierCombination(false, true, false),
                    onPress = { runIfNoScreen { MC.connection?.sendCommand("copy") } }
                ),
                KeySpec(
                    id = "protool-paste",
                    key = InputConstants.KEY_V,
                    modifiers = AmecsKeyModifierCombination(false, true, false),
                    onPress = { runIfNoScreen { MC.connection?.sendCommand("paste") } }
                ),
                KeySpec(
                    id = "protool-cut",
                    key = InputConstants.KEY_X,
                    modifiers = AmecsKeyModifierCombination(false, true, false),
                    onPress = { runIfNoScreen { MC.connection?.sendCommand("cut") } }
                ),
                KeySpec(
                    id = "protool-undo",
                    key = InputConstants.KEY_Z,
                    modifiers = AmecsKeyModifierCombination(false, true, false),
                    onPress = { runIfNoScreen { MC.connection?.sendCommand("undo") } }
                )
            )
        )
    }

}