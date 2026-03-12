package net.moying.randomthings.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.moying.randomthings.handler.ItemCatcher;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerGameMode.class)
public class ServerPlayerGameModMixin {

    @Shadow
    public ServerLevel level;
    @Shadow
    @Final
    public ServerPlayer player;

    @Inject(method = "destroyBlock", at = @At("HEAD"))
    public void preHarvest(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        ItemStack tool = player.getMainHandItem();
        if (tool != ItemStack.EMPTY && tool.getEnchantmentLevel(level.registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .getOrThrow(ResourceKey.create(Registries.ENCHANTMENT,
                        ResourceLocation.parse("randomthings:magnetic")))) != 0) {
            ItemCatcher.startCatching();
            ItemCatcher.player = player;
            ItemCatcher.world = level;
        }
    }

    @Inject(method = "destroyBlock", at = @At("RETURN"))
    public void postHarvest(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if ((!ItemCatcher.isUltimine()) && ItemCatcher.isCatching() && ItemCatcher.player != null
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
        }
    }

}
