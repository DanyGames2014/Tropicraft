package net.danygames2014.tropicraft.block.template;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.block.States;
import net.modificationstation.stationapi.api.item.ItemPlacementContext;
import net.modificationstation.stationapi.api.registry.tag.BlockTags;
import net.modificationstation.stationapi.api.state.StateManager;
import net.modificationstation.stationapi.api.state.property.BooleanProperty;
import net.modificationstation.stationapi.api.state.property.IntProperty;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;
import net.modificationstation.stationapi.api.util.Identifier;
import net.modificationstation.stationapi.api.util.math.Direction;

import java.util.List;
import java.util.Random;

public class LeavesBlockTemplate extends TemplateBlock {
    public static final IntProperty DISTANCE = IntProperty.of("distance", 0, 8);
    public static final BooleanProperty PERSISTENT = BooleanProperty.of("persistent");

    public int maxDistance = 7;

    public LeavesBlockTemplate(Identifier identifier, Material material) {
        super(identifier, material);
        setTickRandomly(true);
        setDefaultState(getDefaultState().with(DISTANCE, 0).with(PERSISTENT, false));
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext context) {
        return getDefaultState().with(PERSISTENT, true);
    }

    @Override
    public void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(DISTANCE);
        builder.add(PERSISTENT);
    }

    // Decay Logic
    @Override
    public void neighborUpdate(World world, int x, int y, int z, int id) {
        super.neighborUpdate(world, x, y, z, id);
        if (!world.isRemote) {
            updateDecay(world, x, y, z, false);
        }
    }

    @Override
    public void onTick(World world, int x, int y, int z, Random random) {
        super.onTick(world, x, y, z, random);
        if (!world.isRemote) {
            updateDecay(world, x, y, z, true);
        }
    }

    @Override
    public void onPlaced(World world, int x, int y, int z) {
        super.onPlaced(world, x, y, z);
        if (!world.isRemote) {
            updateDecay(world, x, y, z, false);
        }
    }

    public void updateDecay(World world, int x, int y, int z, boolean decay) {
        BlockState state = world.getBlockState(x, y, z);

        if (state.get(PERSISTENT)) {
            return;
        }

        int distance = maxDistance + 1;

        for (Direction direction : Direction.values()) {
            distance = Math.min(distance, getDistance(world, x + direction.getOffsetX(), y + direction.getOffsetY(), z + direction.getOffsetZ()) + 1);
            if (distance == 1) {
                break;
            }
        }

        if (decay && distance > this.maxDistance) {
            decay(world, x, y, z);
            return;
        }

        int prevDistance = state.get(DISTANCE);
        if (distance != prevDistance) {
            world.setBlockState(x, y, z, state.with(DISTANCE, distance));
            for (Direction side : Direction.values()) {
                if (world.getBlockState(x + side.getOffsetX(), y + side.getOffsetY(), z + side.getOffsetZ()).contains(DISTANCE)) {
                    updateDecay(world, x + side.getOffsetX(), y + side.getOffsetY(), z + side.getOffsetZ(), decay);
                }
            }
        }

    }

    public int getDistance(World world, int x, int y, int z) {
        BlockState state = world.getBlockState(x, y, z);
        if (state.isIn(BlockTags.LOGS, world, x, y, z)) {
            return 0;
        } else if (state.contains(DISTANCE)) {
            return state.get(DISTANCE);
        }
        return maxDistance;
    }

    public void decay(World world, int x, int y, int z) {
        int meta = world.getBlockMeta(x, y, z);
        List<ItemStack> drops = this.getDropList(world, x, y, z, world.getBlockState(x, y, z), meta);
        world.setBlockState(x, y, z, States.AIR.get());
        if (drops != null) {
            for (ItemStack drop : drops) {
                dropStack(world, x, y, z, drop);
            }
        }
    }
}
