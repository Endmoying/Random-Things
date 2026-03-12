package net.moying.randomthings.handler;

import net.moying.randomthings.item.charms.CharmEffects;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public class RTEventHandler {

    @SubscribeEvent
    public void livingEntityUseItem(LivingEntityUseItemEvent.Tick event) {
        CharmEffects.handleGluttonCharm(event);
    }

    @SubscribeEvent
    public void entityJoinLevel(EntityJoinLevelEvent event) {
        ItemCatcher.entityJoinWorld(event);
    }

    public void itemClick(PlayerInteractEvent event) {}

}
