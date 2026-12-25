package net.danygames2014.tropicraft.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.danygames2014.tropicraft.Tropicraft;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BucketItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.States;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = BucketItem.class, priority = 1100)
public class BucketItemMixin {

    @Inject(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getMaterial(III)Lnet/minecraft/block/material/Material;", ordinal = 0, shift = At.Shift.BEFORE), cancellable = true)
    public void fillTheBucket(ItemStack stack, World world, PlayerEntity player, CallbackInfoReturnable<ItemStack> cir, @Local HitResult hitResult) {
        int x = hitResult.blockX;
        int y = hitResult.blockY;
        int z = hitResult.blockZ;

        int blockId = world.getBlockId(x,y,z);
        if (blockId == Tropicraft.tropicsWaterStillLiquidBlock.id || blockId == Tropicraft.tropicsWaterFlowingLiquidBlock.id) {
            world.setBlockState(x, y, z, States.AIR.get());
            cir.setReturnValue(new ItemStack(Tropicraft.tropicsWaterBucket));
        }
    }
}
