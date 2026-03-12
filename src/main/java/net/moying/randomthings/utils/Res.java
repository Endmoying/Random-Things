package net.moying.randomthings.utils;

import net.minecraft.resources.ResourceLocation;

public class Res {

    public static final String NAMESPACE = "randomthings";

    public static ResourceLocation loc(String path) {
        return ResourceLocation.fromNamespaceAndPath(NAMESPACE, path);
    }

}
