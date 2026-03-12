package net.moying.randomthings.handler;

import dev.ftb.mods.ftbultimine.FTBUltimine;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

public class ItemCatcher {

    public static ServerPlayer player;

    public static ServerLevel world;

    static boolean catchingDrop = false;
    static List<ItemStack> catchedDrops = new ArrayList<>();
    static boolean isUltimine = false;

    public static void entityJoinWorld(EntityJoinLevelEvent event) {
        if (!event.getLevel().isClientSide() && event.getEntity() instanceof ItemEntity itemEntity) {
            if (catchingDrop && !event.isCanceled()) {
                itemEntity.setPickUpDelay(50000);
                catchedDrops.add(itemEntity.getItem());
                event.setCanceled(true);
            }
        }
    }

    public static void startCatching() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        Stream.of(stackTrace)
                .filter(stackTraceElement -> stackTraceElement.getClassName().equals(FTBUltimine.class.getName()))
                .forEach(stackTraceElement -> isUltimine = true);
        catchingDrop = true;
    }

    public static boolean isCatching() {
        return catchingDrop;
    }

    public static boolean isUltimine() {
        return isUltimine;
    }

    public static List<ItemStack> stopCatching() {
        ArrayList<ItemStack> ret = new ArrayList<>(catchedDrops);
        catchedDrops.clear();
        catchingDrop = false;
        return ret;
    }

    public static List<ItemStack> stopUltimine() {
        ArrayList<ItemStack> ret = new ArrayList<>(catchedDrops);
        catchedDrops.clear();
        isUltimine = false;
        return ret;
    }

}
