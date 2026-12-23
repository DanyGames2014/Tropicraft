package net.danygames2014.tropicraft.block;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.world.ChunkDecorationListener;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.registry.BlockRegistry;
import net.modificationstation.stationapi.api.tag.TagKey;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.Random;

public class FruitTreeSaplingBlock extends TemplateBlock {
    private final FruitTreeVariant variant;
    
    public FruitTreeSaplingBlock(Identifier identifier, Material material, FruitTreeVariant variant) {
        super(identifier, material);
        this.setTickRandomly(true);
        this.variant = variant;
    }

    @Override
    public boolean onBonemealUse(World world, int x, int y, int z, BlockState state) {
        return generateTree(world, world.random, x, y, z);
    }

    @Override
    public void onTick(World world, int x, int y, int z, Random random) {
        generateTree(world, random, x, y, z);
    }

    @Override
    public boolean canPlaceAt(World world, int x, int y, int z) {
        return world.getBlockState(x, y - 1, z).isIn(TagKey.of(BlockRegistry.INSTANCE.getKey(), Tropicraft.NAMESPACE.id("fruit_tree_grows_on")), world, x, y - 1, z);
    }

    public boolean generateTree(World world, Random random, int x, int y, int z) {
        if (world.isRemote) {
            return false;
        }

        if (world.getBlockState(x, y - 1, z).isIn(TagKey.of(BlockRegistry.INSTANCE.getKey(), Tropicraft.NAMESPACE.id("fruit_tree_grows_on")), world, x, y - 1, z)) {
            switch (variant) {
                case GRAPEFRUIT -> {
                    return ChunkDecorationListener.grapefruitTreeFeature.generate(world, random, x, y, z);
                }
                case LEMON -> {
                    return ChunkDecorationListener.lemonTreeFeature.generate(world, random, x, y, z);
                }
                case ORANGE -> {
                    return ChunkDecorationListener.orangeTreeFeature.generate(world, random, x, y, z);
                }
                case LIME -> {
                    return ChunkDecorationListener.limeTreeFeature.generate(world, random, x, y, z);
                }
            }
        }
        
        return false;
    }

    @Override
    public Box getCollisionShape(World world, int x, int y, int z) {
        return null;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean isOpaque() {
        return false;
    }
}
