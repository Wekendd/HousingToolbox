package dev.wekend.housingtoolbox.feature

import dev.wekend.housingtoolbox.config.HousingToolboxSettings
import dev.wekend.housingtoolbox.util.currentScreen
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.ChatScreen
import net.minecraft.network.chat.ClickEvent
import net.minecraft.network.chat.contents.PlainTextContents

object ChatInput {

    fun registerListener() {
        ClientReceiveMessageEvents.GAME.register { message, _ ->
            if (!HousingToolboxSettings.chatAutoOpen.get()) return@register

            val inputRequested = message.siblings.firstOrNull { sibling ->
                (sibling.contents as? PlainTextContents.LiteralContents)?.text() == " [CANCEL]"
            } != null
            if (!inputRequested) return@register

            val prevInput = message.siblings.firstNotNullOfOrNull { sibling ->
                if ((sibling.contents as? PlainTextContents.LiteralContents)?.text() == " [PREVIOUS]") {
                    (sibling.style.clickEvent as? ClickEvent.SuggestCommand)?.command
                } else null
            }

            val client = Minecraft.getInstance()

            // Ignore server's close screen packet for 20 ticks
            IgnoreCloseScreens.startIgnoring(20)
            ClientTickEvents.END_LEVEL_TICK.register { IgnoreCloseScreens.tick() }

            val chatScreen = if (HousingToolboxSettings.chatIncludePrevious.get() && prevInput != null) {
                ChatScreen(prevInput, false)
            } else {
                ChatScreen("", false)
            }

            client.currentScreen = chatScreen
        }
    }

    object IgnoreCloseScreens {
        private var ignoreTicks = 0

        fun tick() {
            if (ignoreTicks > 0) ignoreTicks--
        }

        fun startIgnoring(ticks: Int) {
            ignoreTicks = ticks
        }

        fun shouldIgnore(): Boolean = ignoreTicks > 0
    }

}