package net.carbonmc.graphene.mixin.events;

import com.mojang.authlib.GameProfile;
import net.carbonmc.graphene.util.PearlsChunkMap;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * &#064;Author:  KSmc_brigade
 * &#064;Date:  2025/8/18 下午2:34
 */
@Mixin(ServerPlayer.class)
public abstract class PlayerCloneEventMixin extends Player {
    public PlayerCloneEventMixin(Level level, BlockPos pos, float yRot, GameProfile gameProfile) {
        super(level, pos, yRot, gameProfile);
    }

    @Inject(method = "restoreFrom",at = @At("TAIL"))
    public void restore(ServerPlayer that, boolean keepEverything, CallbackInfo ci){
        PearlsChunkMap.onPlayerClone(this,that);
    }
}
