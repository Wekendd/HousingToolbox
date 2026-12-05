package dev.wekend.housingtoolbox.config

import dev.isxander.yacl3.config.v3.register
import dev.isxander.yacl3.dsl.*
import dev.wekend.housingtoolbox.HousingToolbox
import net.minecraft.client.gui.screens.Screen

fun createSettingsGui(parent: Screen?): Screen = YetAnotherConfigLib(HousingToolbox.MOD_ID) {
    save(HousingToolboxSettings::saveToFile)

    @Suppress("unused")
    val input by categories.registering {
        val anvil by groups.registering {
            options.register(HousingToolboxSettings.anvilEnterConfirm) { toggle() }
            options.register(HousingToolboxSettings.anvilEnterConfirmGlobal) { toggle() }
        }

        val sign by groups.registering {
            options.register(HousingToolboxSettings.signEnterConfirm) { toggle() }
        }

            val chat by groups.registering {
                options.register(HousingToolboxSettings.chatAutoOpen) {
                    defaultDescription()
                    controller = tickBox()
                }
                options.register(HousingToolboxSettings.chatIncludePrevious) {
                    defaultDescription()
                    controller = tickBox()
                }
            }
        }
    }.generateScreen(parent)
        val chat by groups.registering {
            options.register(HousingToolboxSettings.chatAutoOpen) { toggle() }
            options.register(HousingToolboxSettings.chatIncludePrevious) { toggle() }
        }
    }
}.generateScreen(parent)

private fun OptionDsl<*>.defaultDescription() {
    descriptionBuilder { addDefaultText() }
}

/** Boolean option with a tick box and the default description. */
private fun OptionDsl<Boolean>.toggle() {
    defaultDescription()
    controller = tickBox()
}