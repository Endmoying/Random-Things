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
import net.moying.randomthings.handler.ItemCatcher;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FTBUltimine.class)
public class FTBUltimineMixin {

    @Inject(method = "blockBroken", at = @At(value = "INVOKE", target = "Ldev/architectury/networking/NetworkManager;sendToPlayer(Lnet/minecraft/server/level/ServerPlayer;Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload;)V"))
    public void blockBroken(Level world, BlockPos pos, BlockState state, ServerPlayer player, IntValue xp,
            CallbackInfoReturnable<EventResult> cir) {
        if (ItemCatcher.isUltimine() && ItemCatcher.isCatching() && ItemCatcher.player != null
                && ItemCatcher.world != null) {
            for (ItemStack is : ItemCatcher.stopCatching()) {
                ItemStack stack = is.copy();
                ItemEntity fakeEntity = new ItemEntity(player.level(), player.getX(), player.getY(), player.getZ(),
                        stack);

                ItemEntityPickupEvent event = new ItemEntityPickupEvent.Pre(player, fakeEntity);

                if (!(NeoForge.EVENT_BUS.post(event) instanceof ICancellableEvent iCancellableEvent)
                        || !iCancellableEvent.isCanceled()) {
                    ItemHandlerHelper.giveItemToPlayer(player, stack);
                }
            }
            ItemCatcher.player = null;
            ItemCatcher.world = null;
            ItemCatcher.stopUltimine();
        }
    }

}
