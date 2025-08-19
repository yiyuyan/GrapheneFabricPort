package net.carbonmc.graphene.mixin.other;

import net.carbonmc.graphene.util.KryoNBTUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.JigsawBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;
import java.util.Set;

@Mixin(JigsawBlockEntity.class)
public abstract class MixinJigsawBlockEntity {
    //not be supported in 1.21.6 and later
    /*@Unique private CompoundTag kryo$cachedTag;

    @Inject(method = "saveAdditional", at = @At("HEAD"), cancellable = true)
    private void onSave(ValueOutput p_421767_, CallbackInfo ci) {
        kryo$cachedTag = KryoNBTUtil.optimizeWrite(pTag);
        if (kryo$cachedTag != pTag) {
            Set<String> keys = kryo$cachedTag.keySet();
            for (String key : keys) {
                if (!pTag.contains(key)) {
                    pTag.put(key, Objects.requireNonNull(kryo$cachedTag.get(key)));
                }
            }
            ci.cancel();
        }
    }

    @ModifyVariable(method = "loadAdditional", at = @At("HEAD"), argsOnly = true)
    private ValueInput onLoad(ValueInput value) {
        return KryoNBTUtil.optimizeRead(tag);
    }*/
}