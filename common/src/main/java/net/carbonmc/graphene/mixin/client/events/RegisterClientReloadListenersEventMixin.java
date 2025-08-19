package net.carbonmc.graphene.mixin.client.events;

import net.carbonmc.graphene.client.resources.ResourceManager;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * &#064;Author: KSmc_brigade
 * &#064;Date: 2025/8/18 下午2:55
 */
@Mixin(Minecraft.class)
public class RegisterClientReloadListenersEventMixin {

    @Shadow @Final private ReloadableResourceManager resourceManager;
    @Unique
    private boolean first = true;

    @Inject(method = "isEnforceUnicode",at = @At("HEAD"))
    private void create(CallbackInfoReturnable<Boolean> cir){
        if(!first) return;
        ResourceManager.onRegisterReloadListeners(resourceManager);
        first = true;
    }
}
