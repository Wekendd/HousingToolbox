package dev.wekend.housingtoolbox.mixins.menu;

import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.world.level.block.entity.SignText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractSignEditScreen.class)
public interface SignScreenAccessor {
    //? if >=26.3 {
    @Accessor("text")
    SignText.Mutable getText();
    //?} else {
    /*@Accessor("text")
    SignText getText();
    *///?}
}
