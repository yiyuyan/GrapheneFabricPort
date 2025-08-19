package net.carbonmc.graphene.optimization;

import net.carbonmc.graphene.config.CoolConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public class EntityOptimizer {
    private static final Map<Entity, Long> inactiveEntities = new WeakHashMap<>();

    public static void onEntityJoin(Entity entity) {
        if (!CoolConfig.disableEntityCollisions.get()) return;

        entity.setNoGravity(false);
        entity.noPhysics = false;
        inactiveEntities.put(entity, System.currentTimeMillis());
    }

    public static void onEntityLeave(Entity entity) {
        inactiveEntities.remove(entity);
    }
    
    public static void processInactiveEntities() {
        if (!CoolConfig.disableEntityCollisions.get()) return;
        
        long now = System.currentTimeMillis();
        Iterator<Map.Entry<Entity, Long>> iterator = inactiveEntities.entrySet().iterator();
        
        while (iterator.hasNext()) {
            Map.Entry<Entity, Long> entry = iterator.next();
            Entity entity = entry.getKey();
            if (!entity.isAlive()) {
                iterator.remove();
                continue;
            }
            if (now - entry.getValue() > 10000) {
                entity.setDeltaMovement(Vec3.ZERO);
                entity.setPos(entity.getX(), entity.getY(), entity.getZ());
            }
        }
    }
}