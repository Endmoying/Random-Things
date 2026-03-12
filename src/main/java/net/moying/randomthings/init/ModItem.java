package net.moying.randomthings.init;

import static net.moying.randomthings.Constants.MODID;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.moying.randomthings.item.charms.ItemCharm;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class ModItem {

    public static final DeferredRegister<Item> REGISTER = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static List<ItemStack> ITEMS = new ArrayList<>();
    public static final RegistryObject<Item> gluttonyCharm = REGISTER.register("charm_gluttony", ItemCharm::new);

    public static List<ItemStack> init() {
        Class<ModItem> clazz = ModItem.class;
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            if ("net.minecraftforge.registries.RegistryObject".equals(field.getType().getName())) {
                try {
                    RegistryObject<Item> value = (RegistryObject<Item>) field.get(null);
                    ITEMS.add(new ItemStack(value.get()));
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ITEMS;
    }

}
