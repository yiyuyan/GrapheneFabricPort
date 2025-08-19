package net.carbonmc.graphene.client.resources;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import org.jetbrains.annotations.Nullable;


import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;


public class ResourceManager implements ResourceManagerReloadListener {
    private static final int MAX_CACHED_RESOURCES = 1000;
    private static final Cache<String, byte[]> resourceCache = Caffeine.newBuilder()
            .maximumSize(MAX_CACHED_RESOURCES)
            .build();

    public static void onRegisterReloadListeners(ReloadableResourceManager manager) {
        manager.registerReloadListener(new ResourceManager());
    }

    @Override
    public void onResourceManagerReload(net.minecraft.server.packs.resources.ResourceManager resourceManager) {
        resourceCache.invalidateAll();
    }

    @Nullable
    public static byte[] getCompressedResource(String path) {
        Objects.requireNonNull(path, "Resource path cannot be null");
        if (path.isEmpty()) {
            throw new IllegalArgumentException("Resource path cannot be empty");
        }

        return resourceCache.get(path, k -> {
            try (InputStream input = ResourceManager.class.getResourceAsStream(path)) {
                if (input == null) {
                    throw new IOException("Resource not found: " + path);
                }
                return input.readAllBytes();
            } catch (Exception e) {
                throw new RuntimeException("Failed to load resource: " + path, e);
            }
        });
    }
}