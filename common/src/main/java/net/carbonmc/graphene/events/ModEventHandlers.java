package net.carbonmc.graphene.events;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import net.carbonmc.graphene.particles.AsyncParticleHandler;

import java.util.concurrent.TimeUnit;

public class ModEventHandlers {
    private static final Cache<String, Boolean> INIT_CACHE = Caffeine.newBuilder()
            .maximumSize(1)
            .expireAfterWrite(1, TimeUnit.HOURS)
            .build();

    public static void register() {
        if (INIT_CACHE.getIfPresent("registered") != null) {
            return;
        }
        INIT_CACHE.put("registered", true);
    }

    public static void onCommonSetup() {
        if (INIT_CACHE.getIfPresent("initialized") != null) {
            return;
        }

        AsyncParticleHandler.init();
        INIT_CACHE.put("initialized", true);
    }
}