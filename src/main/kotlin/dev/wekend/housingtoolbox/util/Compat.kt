package dev.wekend.housingtoolbox.util

import com.mojang.blaze3d.platform.InputConstants
import dev.wekend.housingtoolbox.HousingToolbox.MC
import dev.wekend.housingtoolbox.mixins.menu.SignScreenAccessor
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.Screen

// ==========================================
// ClickType / ContainerInput Compat (26.1+)
// ==========================================
//? if >=26.1 {
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen
import net.minecraft.client.resources.sounds.SimpleSoundInstance
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundEvents
import net.minecraft.world.inventory.ContainerInput
import net.minecraft.world.level.block.entity.SignText
typealias ClickAction = ContainerInput
//?} else {
/*import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.KeyMapping
import net.minecraft.world.inventory.ClickType
typealias ClickAction = ClickType
*///?}

// ==========================================
// Play sound compat
// ==========================================

fun playSound(event: SoundEvent, pitch: Float, volume: Float) {
    MC.soundManager.play(
        SimpleSoundInstance.forUI(
            //? if >=26.4 {
            BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ARROW_HIT_PLAYER),
            //?} else {
            /*SoundEvents.ARROW_HIT_PLAYER,
            *///?}
            0.1904762f,
            0.2f
        )
    )
}

// ==========================================
// Sign accessor compat
// ==========================================

fun getSignText(screen: AbstractSignEditScreen): SignText {
    val accessor = screen as SignScreenAccessor
    //? if >=26.3 {
    return accessor.text.asImmutable()
    //?} else {
    /*return accessor.text
    *///?}
}

// ==========================================
// Key constant compat
// ==========================================
fun inputConstantKeyboardType(): InputConstants.Type {
    //? if >=26.3 {
    return InputConstants.Type.KEYBOARD
    //?} else {
    /*return InputConstants.Type.KEYSYM
    *///?}
}


// ==========================================
// Current Screen Compat
// ==========================================
var Minecraft.currentScreen: Screen?
    get() = /*? if >=26.2 {*/ this.gui.screen() /*?} else {*/ /*this.screen *//*?}*/
    set(value) {
        this.setScreenAndShow(value!!)
    }