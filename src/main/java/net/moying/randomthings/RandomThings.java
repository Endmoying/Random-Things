package net.moying.randomthings;

import static net.moying.randomthings.Constants.MODID;

import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.moying.randomthings.handler.RTEventHandler;
import net.moying.randomthings.init.ModItem;
import net.moying.randomthings.init.ModMenu;
import net.moying.randomthings.init.ModTab;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(MODID)
public class RandomThings {
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    @SuppressWarnings("removal")
    public RandomThings() {
        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        MinecraftForge.EVENT_BUS.register(this);
        ModItem.REGISTER.register(modEventBus);
        ModTab.REGISTER.register(modEventBus);
        ModMenu.REGISTER.register(modEventBus);
        RTEventHandler eventHandler = new RTEventHandler();
        MinecraftForge.EVENT_BUS.register(eventHandler);
    }

    public RandomThings(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);
        ModItem.REGISTER.register(modEventBus);
        ModTab.REGISTER.register(modEventBus);
        ModMenu.REGISTER.register(modEventBus);
//        ModComponents.COMPONENTS.register(modEventBus);

        RTEventHandler eventHandler = new RTEventHandler();
        MinecraftForge.EVENT_BUS.register(eventHandler);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.logDirtBlock)
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));

        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

}
