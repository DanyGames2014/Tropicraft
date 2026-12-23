package net.danygames2014.tropicraft.world.feature;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.block.FruitTreeLeavesBlock;
import net.danygames2014.tropicraft.block.FruitTreeSaplingBlock;
import net.danygames2014.tropicraft.block.FruitTreeVariant;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.Feature;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.registry.BlockRegistry;
import net.modificationstation.stationapi.api.tag.TagKey;

import java.util.Random;

public class FruitTreeFeature extends Feature {
    private final BlockState leavesState;

    public FruitTreeFeature(FruitTreeVariant treeType) {
        switch (treeType) {
            case GRAPEFRUIT -> {
                this.leavesState = Tropicraft.grapefruitTreeLeaves.getDefaultState();
            }
            case LEMON -> {
                this.leavesState = Tropicraft.lemonTreeLeaves.getDefaultState();
            }
            case ORANGE -> {
                this.leavesState = Tropicraft.orangeTreeLeaves.getDefaultState();
            }
            case LIME -> {
                this.leavesState = Tropicraft.limeTreeLeaves.getDefaultState();
            }
            default -> {
                throw new IllegalArgumentException("Cannot create a fruit tree feature of type: " + treeType);
            }
        }
    }

    @Override
    public boolean generate(World world, Random random, int x, int y, int z) {
        int trunkHeight = random.nextInt(3) + 4;
        int canopyTopY = y + trunkHeight;
        int clearanceTopY = canopyTopY + 1;

        // If the tree is too high or low in world, return
        if (y <= world.getBottomY() || clearanceTopY >= world.getHeight()) {
            return false;
        }

        // Check if the area around the tree is clear
        boolean hasClearance = true;
        for (int checkY = y; checkY <= clearanceTopY && hasClearance; checkY++) {
            int radius = 1;
            if (checkY == y) {
                radius = 0;
            } else if (checkY >= clearanceTopY - 2) {
                radius = 2;
            }

            for (int checkX = x - radius; checkX <= x + radius && hasClearance; checkX++) {
                for (int checkZ = z - radius; checkZ <= z + radius; checkZ++) {
                    BlockState state = world.getBlockState(checkX, checkY, checkZ);
                    if (state.isAir() || state.isOf(Block.LEAVES) || state.getBlock() instanceof FruitTreeLeavesBlock || state.getBlock() instanceof FruitTreeSaplingBlock) {
                        continue;
                    }
                    
                    hasClearance = false;
                    break;
                }
            }
        }

        // If the tree does not have clearance, we don't generate here
        if (!hasClearance) {
            return false;
        }

        // Check if the fruit tree can grow on this spot
        if (!world.getBlockState(x, y - 1, z).isIn(TagKey.of(BlockRegistry.INSTANCE.getKey(), Tropicraft.NAMESPACE.id("fruit_tree_grows_on")), world, x, y - 1, z)) {
            return false;
        }

        // Set the ground block below to dirt
        world.setBlockWithoutNotifyingNeighbors(x, y - 1, z, Block.DIRT.id);

        // Generate leaves
        for (int leafY = y - 3 + trunkHeight; leafY <= y + trunkHeight; leafY++) {
            int yOffsetFromTop = leafY - (y + trunkHeight);
            int leafRadius = 1 - yOffsetFromTop / 2;

            for (int leafX = x - leafRadius; leafX <= x + leafRadius; leafX++) {
                int dx = leafX - x;

                for (int leafZ = z - leafRadius; leafZ <= z + leafRadius; leafZ++) {
                    int dz = leafZ - z;
                    if ((Math.abs(dx) == leafRadius && Math.abs(dz) == leafRadius && (random.nextInt(2) == 0 || yOffsetFromTop == 0)) || Block.BLOCKS_OPAQUE[world.getBlockId(leafX, leafY, leafZ)]) {
                        continue;
                    }

                    world.setBlockState(
                            leafX,
                            leafY,
                            leafZ,
                            leavesState.with(FruitTreeLeavesBlock.HAS_FRUIT, random.nextBoolean())
                    );
                }
            }
        }
        
        // Generate trunk
        for (int trunkYOffset = 0; trunkYOffset < trunkHeight; trunkYOffset++) {
            // Get the state at the position and see if it can be replaced
            BlockState state = world.getBlockState(x, y + trunkYOffset, z);
            if (state.isAir() || state.isOf(Block.LEAVES) || state.getBlock() instanceof FruitTreeLeavesBlock || state.getBlock() instanceof FruitTreeSaplingBlock) {
                world.setBlock(x, y + trunkYOffset, z, Block.LOG.id);
            }
        }

        return true;
    }
}
