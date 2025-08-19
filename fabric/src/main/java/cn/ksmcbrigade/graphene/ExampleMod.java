package cn.ksmcbrigade.graphene;

import net.carbonmc.graphene.events.ModEventHandlers;
import net.carbonmc.graphene.optimization.ChunkManager;
import net.carbonmc.graphene.optimization.EntityActivator;
import net.carbonmc.graphene.optimization.EntityOptimizer;
import net.carbonmc.graphene.optimization.MemoryCleaner;
import net.carbonmc.graphene.particles.AsyncParticleHandler;
import net.carbonmc.graphene.util.KillMobsCommand;
import net.carbonmc.graphene.util.PearlsChunkMap;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

public class ExampleMod implements ModInitializer {
    
    @Override
    public void onInitialize() {
        
        // This method is invoked by the Fabric mod loader when it is ready
        // to load your mod. You can access Fabric and Common code in this
        // project.

        // Use Fabric to bootstrap the Common mod.
        Constants.LOG.info("Hello Fabric world!");
        CommonClass.init();
        ModEventHandlers.register();
        ModEventHandlers.onCommonSetup();
        CommandRegistrationCallback.EVENT.register((commandDispatcher, commandBuildContext, commandSelection) -> KillMobsCommand.register(commandDispatcher));

        ServerTickEvents.END_SERVER_TICK.register(minecraftServer -> {
            if (minecraftServer.getTickCount() % 6000 == 0) {   // 5 分钟
                for (ServerLevel allLevel : minecraftServer.getAllLevels()) {
                    PearlsChunkMap.get(allLevel).setDirty();
                }
            }
            AsyncParticleHandler.onServerTick();
            ChunkManager.onServerTick(minecraftServer);
            EntityActivator.onServerTick(minecraftServer);
            MemoryCleaner.onServerTick(minecraftServer);
        });

        ServerEntityEvents.ENTITY_LOAD.register((entity, serverLevel) -> EntityOptimizer.onEntityJoin(entity));

        ServerEntityEvents.ENTITY_UNLOAD.register((entity, serverLevel) -> EntityOptimizer.onEntityLeave(entity));
    }
}
