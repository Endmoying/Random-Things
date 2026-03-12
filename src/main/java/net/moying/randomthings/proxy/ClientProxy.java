package net.moying.randomthings.proxy;

import net.neoforged.neoforge.common.NeoForge;

public class ClientProxy extends Proxy {

    @Override
    public void onPreInit() {
        NeoForge.EVENT_BUS.register(this);
    }

    public void onModelBake() {

    }

}
