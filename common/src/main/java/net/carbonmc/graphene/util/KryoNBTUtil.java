package net.carbonmc.graphene.util;

import net.minecraft.nbt.CompoundTag;

import java.util.Optional;

public class KryoNBTUtil {
    public static final String KRYO_MARKER = "KryoData";

    public static CompoundTag optimizeWrite(CompoundTag original) {
        if (original == null || original.isEmpty())
            return original;

        byte[] kryoData = KryoContext.serialize(original);
        CompoundTag optimized = new CompoundTag();
        optimized.putByteArray(KRYO_MARKER, kryoData);
        return optimized;
    }

    public static CompoundTag optimizeRead(CompoundTag tag) {
        if (tag == null || !tag.contains(KRYO_MARKER))
            return tag;

        Optional<byte[]> bytes = tag.getByteArray(KRYO_MARKER);
        byte[] kryoData = bytes.orElseGet(() -> new byte[]{});
        return KryoContext.deserialize(kryoData);
    }
}