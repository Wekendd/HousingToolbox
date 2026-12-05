package dev.wekend.housingtoolbox.mixins.client;

import dev.wekend.housingtoolbox.HousingToolbox;
import dev.wekend.housingtoolbox.config.HousingToolboxSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class ProtoolWandClickMixin {
    @Shadow public LocalPlayer player;
    @Shadow public HitResult hitResult;

    @Unique
    private void sendCommand(String cmd) {
        Minecraft MC = HousingToolbox.INSTANCE.getMC();
        ClientPacketListener connection = MC.getConnection();
        if (connection != null) {
            connection.sendCommand(cmd);
        }
    }

    @Unique
    private void playSound() {
        Minecraft MC = HousingToolbox.INSTANCE.getMC();
        MC.getSoundManager().play(
                SimpleSoundInstance.forUI(SoundEvents.ARROW_HIT_PLAYER, 0.1904762f, 0.2f)
        );
    }

    @Unique
    private boolean housingtoolbox$aimingAtAir() {
        return hitResult == null || hitResult.getType() == HitResult.Type.MISS;
    }

    @Unique
    private boolean housingtoolbox$isProtoolWand(ItemStack item) {
        net.minecraft.world.item.component.CustomData data = item.get(DataComponents.CUSTOM_DATA);
        if (data == null) return false;
        return data.copyTag().getString("item_id").orElse("").equals("protool_region_selector");
    }

    @Inject(method = "startAttack", at = @At("HEAD"))
    private void housingtoolbox$leftClick(CallbackInfoReturnable<Boolean> cir) {
        if (!HousingToolboxSettings.INSTANCE.getProtoolsClickAir().get()) return;
        if (player == null || !housingtoolbox$aimingAtAir()) return;
        // System.out.println(player.getMainHandItem().getComponentsPatch());
        if (housingtoolbox$isProtoolWand(player.getMainHandItem())) {
            sendCommand("pos2");
            playSound();
        }
    }

    @Inject(method = "startUseItem", at = @At("HEAD"))
    private void housingtoolbox$rightClick(CallbackInfo ci) {
        if (!HousingToolboxSettings.INSTANCE.getProtoolsClickAir().get()) return;
        if (player == null || !housingtoolbox$aimingAtAir()) return;
        if (housingtoolbox$isProtoolWand(player.getMainHandItem())) {
            sendCommand("pos1");
            playSound();
        }
    }
}
