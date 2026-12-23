package net.danygames2014.tropicraft.item;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.block.PineappleBlock;
import net.danygames2014.tropicraft.world.feature.FlowerPatchFeature;
import net.danygames2014.tropicraft.world.feature.PineapplePatchFeature;
import net.minecraft.block.Block;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.template.item.TemplateItem;
import net.modificationstation.stationapi.api.util.Identifier;

public class FertilizerItem extends TemplateItem {
    public FertilizerItem(Identifier identifier) {
        super(identifier);
    }

    @Override
    public boolean useOnBlock(ItemStack stack, PlayerEntity user, World world, int x, int y, int z, int side) {
        if (world.isRemote) {
            return true;
        }

        BlockState state = world.getBlockState(x, y, z);

        // First try the bonemeal API
        if (state.getBlock().onBonemealUse(world, x, y, z, state)) {
            return true;
        }

        // If that fails, we try to bonemeal grass
        if (!state.isOf(Block.GRASS_BLOCK)) {
            return false;
        }

        for (int attempt = 0; attempt < 48; attempt++) {
            int blockX = x + (random.nextInt(8) - 4);
            int blockZ = z + (random.nextInt(8) - 4);

            BlockState toPlace = getRandomFlower();
            
            if (toPlace != null) {
                int toPlaceMeta = toPlace.isOf(Block.GRASS) ? 1 : 0;

                for (int yOffset = -3; yOffset < 3; yOffset++) {
                    if (toPlace.getBlock().canPlaceAt(world, blockX, y + yOffset, blockZ)) {
                        world.setBlockState(blockX, y + yOffset, blockZ, toPlace, toPlaceMeta);
                        break;
                    }
                }
            }
        }

        stack.count--;
        return true;
    }
    
    public BlockState getRandomFlower() {
        if (random.nextInt(3) == 0) {
            return Block.GRASS.getDefaultState();
        }
        
        if (random.nextInt(7) == 0) {
            return Block.DANDELION.getDefaultState();
        }
        
        if (random.nextInt(7) == 0) {
            return Block.ROSE.getDefaultState();
        }

        if (random.nextInt(9) == 0) {
            return FlowerPatchFeature.flowers[0];
        }
        
        if (random.nextInt(9) == 0) {
            return FlowerPatchFeature.flowers[random.nextInt(0, 15)];
        }
        
        if (random.nextInt(9) == 0) {
            return FlowerPatchFeature.flowers[random.nextInt(0, 15)];
        }
        
        if (random.nextInt(9) == 0) {
            return Tropicraft.pineapple.getDefaultState().with(PineappleBlock.PINEAPPLE_HALF, PineappleBlock.PineappleHalf.BOTTOM);
        }
        
        if (random.nextInt(8) == 0) {
            return FlowerPatchFeature.flowers[15];
        }

        return null;
    }
    
}
