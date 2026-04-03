package net.moying.randomthings.addons.curios;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.util.LazyOptional;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

public class CuriosAddon {

    public static String CURIOS_MOD_ID = "curios";

    public static List<ItemStack> getStacksFromPlayer(Player player, final Item item) {
        final List<ItemStack> stacks = new ArrayList<>();
        LazyOptional<ICuriosItemHandler> inventory = CuriosApi.getCuriosInventory(player);
        inventory.map(ICuriosItemHandler::getCurios).map(Map::values).ifPresent(handlers -> {
            for (final ICurioStacksHandler curiosStack : handlers) {
                final IDynamicStackHandler stackHandler = curiosStack.getStacks();
                for (int i = 0; i < stackHandler.getSlots(); i++) {
                    final ItemStack stack = stackHandler.getStackInSlot(i);
                    if (stack.getItem() == item) {
                        stacks.add(stack);
                    }
                }
            }
        });
        return stacks;
    }

}
