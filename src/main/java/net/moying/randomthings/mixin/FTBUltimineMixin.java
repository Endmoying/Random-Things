package net.moying.randomthings.mixin;

import dev.architectury.event.EventResult;
import dev.architectury.utils.value.IntValue;
import dev.ftb.mods.ftbultimine.FTBUltimine;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.items.ItemHandlerHelper;
import net.moying.randomthings.handler.ItemCatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FTBUltimine.class)
public class FTBUltimineMixin {

    @Inject(method = "blockBroken", at = @At(value = "INVOKE", target = "Ldev/ftb/mods/ftbultimine/net/SendShapePacket;sendTo(Lnet/minecraft/server/level/ServerPlayer;)V"))
    public void blockBroken(Level world, BlockPos pos, BlockState state, ServerPlayer player, IntValue xp,
            CallbackInfoReturnable<EventResult> cir) {
        if (ItemCatcher.isUltimine() && ItemCatcher.isCatching() && ItemCatcher.player != null
                && ItemCatcher.world != null) {
            for (ItemStack is : ItemCatcher.stopCatching()) {
                ItemStack stack = is.copy();
                ItemEntity fakeEntity = new ItemEntity(player.level(), player.getX(), player.getY(), player.getZ(),
                        stack);

                EntityItemPickupEvent event = new EntityItemPickupEvent(player, fakeEntity);

                if (!MinecraftForge.EVENT_BUS.post(event)) {
                    ItemHandlerHelper.giveItemToPlayer(player, stack);
                }
            }
            ItemCatcher.player = null;
            ItemCatcher.world = null;
            ItemCatcher.stopUltimine();
        }
    }

}
