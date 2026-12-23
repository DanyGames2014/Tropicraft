package net.danygames2014.tropicraft.world.structure;

import net.danygames2014.tropicraft.Tropicraft;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.BlockState;

import java.util.Random;

public class TreeStructure extends Structure {
    public BlockState trunkBlockState;
    public CollisionType trunkCollisionType;
    private final Random random = new Random();

    public TreeStructure(BlockState trunkBlockState, CollisionType trunkCollisionType) {
        super();
        this.trunkBlockState = trunkBlockState;
        this.trunkCollisionType = trunkCollisionType;
    }

    public boolean checkCollision(World world, int x, int y, int z, int trunkHeight) {
        for (int i = 0; i < trunkHeight; i++) {
            if (!isReplaceable(world, x, y + i, z) && (trunkCollisionType == CollisionType.DONT_GENERATE)) {
                return false;
            }
        }

        return super.checkCollision(world, x, y + trunkHeight, z);
    }

    public boolean generate(World world, int x, int y, int z, int trunkHeight) {
        if (!checkCollision(world, x, y, z, trunkHeight)) {
            return false;
        }

        for (int i = 0; i < trunkHeight; i++) {
            this.placeState(world, x, y+i, z, trunkBlockState, trunkCollisionType);
        }

        for (StructureBlockEntry block : this.blocks) {
            placeBlock(world, x, y+trunkHeight, z, block, Rotation.NONE);
        }

        return true;
    }

    @Override
    public boolean placeState(World world, int x, int y, int z, BlockState state, CollisionType collisionType) {
        if (state.isOf(Tropicraft.coconut)) {
            if (random.nextInt(2) == 1) {
                return false;
            }
        }
        
        return super.placeState(world, x, y, z, state, collisionType);
    }
}
