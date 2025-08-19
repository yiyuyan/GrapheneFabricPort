// culling.client.mixin.net.carbonmc.graphene.EntityRendererMixin.java
package net.carbonmc.graphene.mixin.client.renderer.jump;

import com.mojang.blaze3d.vertex.PoseStack;
import net.carbonmc.graphene.config.CoolConfig;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public class EntityJumpRendererMixin {
    @Inject(
            method = "render(Lnet/minecraft/world/entity/Entity;DDDFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private <E extends Entity> void onRender(E entity, double p_114386_, double p_114387_, double p_114388_, float p_114389_, PoseStack p_114391_, MultiBufferSource bufferSource, int p_114393_, CallbackInfo ci) {

        if (CoolConfig.skipOutlineWhenNoGlowing.get() &&
                bufferSource instanceof OutlineBufferSource &&
                !entity.isCurrentlyGlowing()) {
            ci.cancel();
        }
    }
}