package net.carbonmc.graphene.optimization;

import net.carbonmc.graphene.config.CoolConfig;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;

import java.util.HashMap;
import java.util.Map;

public class ChunkManager {
    private static final Map<ChunkPos, Long> chunkAccessTimes = new HashMap<>();

    public static void onServerTick(MinecraftServer server) {
        
        long currentTime = System.currentTimeMillis();
        long unloadThreshold = CoolConfig.chunkUnloadDelay.get() * 1000L;
        for (ServerLevel level : server.getAllLevels()) {
            level.getPlayers(player -> {
                ChunkPos pos = new ChunkPos(player.chunkPosition().x, player.chunkPosition().z);
                chunkAccessTimes.put(pos, currentTime);
                return false;
            });
        }

        chunkAccessTimes.entrySet().removeIf(entry -> {
            if (currentTime - entry.getValue() > unloadThreshold) {
                for (ServerLevel level : server.getAllLevels()) {
                    if (level.getChunkSource().hasChunk(entry.getKey().x, entry.getKey().z)) {
                        level.getChunkSource().tick(() -> true, true);
                    }
                }
                return true;
            }
            return false;
        });
    }
}