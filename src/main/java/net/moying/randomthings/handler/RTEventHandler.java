package net.moying.randomthings.handler;

import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.moying.randomthings.item.charms.CharmEffects;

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
