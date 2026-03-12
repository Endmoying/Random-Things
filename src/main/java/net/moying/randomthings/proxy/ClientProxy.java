package net.moying.randomthings.proxy;

import net.minecraftforge.common.MinecraftForge;

public class ClientProxy extends Proxy {

    @Override
    public void onPreInit() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    public void onModelBake() {

    }

}
