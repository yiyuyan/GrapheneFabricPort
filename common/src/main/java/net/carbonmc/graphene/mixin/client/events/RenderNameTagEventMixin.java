package net.carbonmc.graphene.mixin.client.events;

import net.carbonmc.graphene.client.ItemCountRenderer;
import net.carbonmc.graphene.client.TextR;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import javax.annotation.Nullable;

/**
 * &#064;Author:  KSmc_brigade
 * &#064;Date:  2025/8/18 下午2:20
 */
@Mixin(EntityRenderer.class)
public abstract class RenderNameTagEventMixin<T extends Entity, S extends EntityRenderState> {

    @Shadow @Nullable protected abstract Component getNameTag(T entity);

    @Redirect(method = "extractRenderState",at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/EntityRenderer;getNameTag(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/network/chat/Component;"))
    private Component modifyText(EntityRenderer instance, T entity){
        Component r = this.getNameTag(entity);
        if(r==null) return null;
        TextR textR = new TextR(r);
        ItemCountRenderer.onNameTagRender(entity,textR);
        return textR.text;
    }
}
