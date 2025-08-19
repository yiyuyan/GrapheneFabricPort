package net.carbonmc.graphene.optimization;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;

public class EntityActivator {
    private static final Map<Entity, Boolean> activeEntities = new HashMap<>();

    public static void onServerTick(MinecraftServer server) {
        if (server.getTickCount() % 200 == 0) {
            activeEntities.keySet().removeIf(e -> !e.isAlive());
        }
    }
    
    public static boolean isEntityActive(Entity entity) {
        if (!activeEntities.containsKey(entity)) {
            updateEntityActivity(entity);
        }
        return activeEntities.get(entity);
    }
    
    private static void updateEntityActivity(Entity entity) {
        boolean active = false;

        for (Player player : entity.level().players()) {
            if (player.distanceToSqr(entity) < 1024) {
                active = true;
                break;
            }
        }
        if (!active) {
            active = entity.level().getNearestPlayer(entity, 64) != null;
        }
        
        activeEntities.put(entity, active);
    }
}