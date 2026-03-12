package net.moying.randomthings.init;

import static net.moying.randomthings.Constants.MODID;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.moying.randomthings.item.charms.ItemCharm;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class ModItem {

    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(MODID);
    public static List<ItemStack> ITEMS = new ArrayList<>();
    public static final DeferredItem<Item> gluttonyCharm = REGISTER.register("charm_gluttony", ItemCharm::new);

    public static List<ItemStack> init() {
        Class<ModItem> clazz = ModItem.class;
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            if ("net.neoforged.neoforge.registries.DeferredItem".equals(field.getType().getName())) {
                try {
                    DeferredItem<Item> value = (DeferredItem<Item>) field.get(null);
                    ITEMS.add(new ItemStack(value.get()));
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ITEMS;
    }

}
