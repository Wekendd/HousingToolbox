package dev.wekend.housingtoolbox.feature

import com.mojang.blaze3d.platform.InputConstants
import dev.wekend.housingtoolbox.config.HousingToolboxSettings
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents
import net.minecraft.client.gui.screens.inventory.AnvilScreen
import net.minecraft.world.inventory.ContainerInput
import net.minecraft.world.item.Items

object AnvilInput {

    fun registerListener() {
        ScreenEvents.AFTER_INIT.register { client, screen, _, _, ->
            if (screen !is AnvilScreen) return@register

            ScreenKeyboardEvents.beforeKeyPress(screen).register { _, keyEvent ->
                if (!HousingToolboxSettings.anvilEnterConfirm.get()) return@register
                if (keyEvent.key() != InputConstants.KEY_RETURN) return@register

                if (!HousingToolboxSettings.anvilEnterConfirmGlobal.get()) {
                    val item = screen.menu.getSlot(0).item
                    if (item.isEmpty || !item.`is`(Items.PAPER)) return@register
                }

                val gameMode = client.gameMode ?: return@register
                val player = client.player ?: return@register

                gameMode.handleContainerInput(screen.menu.containerId, 2, 0, ContainerInput.PICKUP, player)
            }
        }
    }

}