// culling.client.mixin.net.carbonmc.graphene.EntityRendererMixin.java
package net.carbonmc.graphene.mixin.client.renderer.jump;

import com.mojang.blaze3d.vertex.PoseStack;
import net.carbonmc.graphene.config.CoolConfig;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public class EntityJumpRendererMixin {
    /*@Inject(
            method = "shouldRender",
            at = @At("HEAD"),
            cancellable = true
    )
    private <E extends Entity> void onRender(E entity, Frustum frustum, double camX, double camY, double camZ, CallbackInfoReturnable<Boolean> cir) {
        if (CoolConfig.skipOutlineWhenNoGlowing.get() &&
                entity instanceof OutlineBufferSource &&
                !entity.isCurrentlyGlowing()) {
            cir.setReturnValue(false);
        }
    }*/
}