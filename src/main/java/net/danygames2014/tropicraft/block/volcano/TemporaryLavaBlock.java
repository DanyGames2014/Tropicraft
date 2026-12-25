package net.danygames2014.tropicraft.block.volcano;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.state.StateManager;
import net.modificationstation.stationapi.api.state.property.BooleanProperty;
import net.modificationstation.stationapi.api.template.block.TemplateFlowingLiquidBlock;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.Random;

public class TemporaryLavaBlock extends TemplateFlowingLiquidBlock {
    public static BooleanProperty DECAYING = BooleanProperty.of("decaying");


    public TemporaryLavaBlock(Identifier identifier) {
        super(identifier, Material.LAVA);
        this.setDefaultState(this.getDefaultState().with(DECAYING, false));
    }

    @Override
    public void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(DECAYING);
    }

    @Override
    public void onTick(World world, int x, int y, int z, Random random) {
        BlockState blockState = world.getBlockState(x, y, z);

        if(blockState.get(DECAYING)) {
            world.setBlock(x, y, z, 0);
        } else {
            world.setBlockState(x, y, z, blockState.with(DECAYING, true));
            super.onTick(world, x, y, z, random);
        }
    }

    @Override
    public void convertToSource(World world, int x, int y, int z) {

    }
}
