package dev.wekend.housingtoolbox.mixins.menu;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.isxander.yacl3.config.v3.KotlinExtsKt;
import dev.wekend.housingtoolbox.HousingToolbox;
import dev.wekend.housingtoolbox.config.HousingToolboxSettings;
import dev.wekend.housingtoolbox.util.CompatKt;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Objects;

@Mixin(ClientPacketListener.class)
public class MenuSoundMixin {
    @WrapOperation(
            method = "handleSoundEvent",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;playSeededSound(Lnet/minecraft/world/entity/Entity;DDDLnet/minecraft/core/Holder;Lnet/minecraft/sounds/SoundSource;FFJ)V")
    )
    private void housingtoolbox$filterSound(ClientLevel instance, @Nullable Entity except, double x, double y, double z, Holder<SoundEvent> sound, SoundSource source, float volume, float pitch, long seed, Operation<Void> original) {
         // System.out.println(sound.unwrapKey().map(k -> k.identifier().toString()).orElse(sound.value().location().toString()) + " vol=" + volume + " pit=" + pitch);

        if (CompatKt.getCurrentScreen(HousingToolbox.INSTANCE.getMC()) instanceof ContainerScreen) {
            String id = sound.unwrapKey().map(k -> k.identifier().toString()).orElse(sound.value().location().toString());

            if (Objects.equals(id, "minecraft:block.note_block.pling") && volume == 8.0f && Math.abs(pitch - 4.047619f) < 0.000001f) {
                switch (KotlinExtsKt.getValue(HousingToolboxSettings.INSTANCE.getMenuSounds())) {
                    case MUTED -> { return; }
                    case SOFTER -> {
                        sound = BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.WOODEN_BUTTON_CLICK_OFF);
                        volume = 0.3f;
                        pitch = 1.2f;
                    }
                    case DEFAULT -> {}
                }
            }

            if (Objects.equals(id, "minecraft:entity.enderman.teleport") && volume == 8.0f && pitch == 0.0f) {
                switch (KotlinExtsKt.getValue(HousingToolboxSettings.INSTANCE.getMenuSounds())) {
                    case MUTED -> { return; }
                    case SOFTER -> {
                        sound = BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.WOODEN_BUTTON_CLICK_OFF);
                        volume = 0.3f;
                        pitch = 0.5f;
                    }
                    case DEFAULT -> {}
                }
            }
        }

        original.call(instance, except, x, y, z, sound, source, volume, pitch, seed);
    }
}
