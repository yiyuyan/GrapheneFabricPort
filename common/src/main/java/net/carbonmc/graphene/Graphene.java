// net.carbonmc.graphene.Graphene.java
package net.carbonmc.graphene;

import cn.ksmcbrigade.graphene.Constants;
import fuzs.forgeconfigapiport.fabric.api.forge.v4.ForgeConfigRegistry;
import net.carbonmc.graphene.config.CoolConfig;
import net.neoforged.fml.config.ModConfig;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

public class Graphene {
	public static final Logger LOGGER = LogManager.getLogger();
	public static final String MODID = "graphene";
	public static final String VERSION = "1.4.0";
	private static final AtomicBoolean isInitialized = new AtomicBoolean(false);
	public static File Graphene_EVENTS_LOG = new File("log/graphene-event-debug.log");

	public Graphene() {
		/*var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		var forgeEventBus = MinecraftForge.EVENT_BUS;*/

		ForgeConfigRegistry.INSTANCE.register(Constants.MOD_ID, ModConfig.Type.COMMON,CoolConfig.SPEC);

		LOGGER.info("Initializing Graphene MOD v{}", VERSION);
	}
}