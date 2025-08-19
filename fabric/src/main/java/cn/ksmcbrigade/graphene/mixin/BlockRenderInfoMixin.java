package cn.ksmcbrigade.graphene.mixin;

import net.carbonmc.graphene.engine.cull.LeafOptiEngine;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.BlockRenderInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * &#064;Author: KSmc_brigade
 * &#064;Date: 2025/8/19 上午11:58
 */
@Mixin(BlockRenderInfo.class)
public class BlockRenderInfoMixin {
    @Shadow public BlockState blockState;

    @Shadow public BlockAndTintGetter blockView;

    @Shadow public BlockPos blockPos;

    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true)
    private void onShouldRenderFace(Direction face, CallbackInfoReturnable<Boolean> cir) {

        if (face!=null && this.blockState.getBlock() instanceof LeavesBlock) {
            cir.setReturnValue(!LeafOptiEngine.shouldCullFace(this.blockView, this.blockPos, face));
        }
    }
}
