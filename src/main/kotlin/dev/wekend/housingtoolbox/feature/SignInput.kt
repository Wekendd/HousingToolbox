package dev.wekend.housingtoolbox.feature

import com.mojang.blaze3d.platform.InputConstants
import dev.wekend.housingtoolbox.config.HousingToolboxSettings
import dev.wekend.housingtoolbox.util.TextUtils
import dev.wekend.housingtoolbox.util.getSignText
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen

object SignInput {

    fun registerListener() {
        ScreenEvents.AFTER_INIT.register { client, screen, _, _, ->
            if (screen !is AbstractSignEditScreen) return@register

            ScreenKeyboardEvents.beforeKeyPress(screen).register { _, keyEvent, ->
                if (!HousingToolboxSettings.signEnterConfirm.get()) return@register
                if (keyEvent.key() != InputConstants.KEY_RETURN) return@register
                if (!TextUtils.isInputSign(getSignText(screen))) return@register

                screen.onClose()
            }
        }
    }

}