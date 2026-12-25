package net.danygames2014.tropicraft.block;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.block.template.LeavesBlockTemplate;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stat.Stats;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.item.ItemPlacementContext;
import net.modificationstation.stationapi.api.registry.ItemRegistry;
import net.modificationstation.stationapi.api.state.StateManager;
import net.modificationstation.stationapi.api.state.property.BooleanProperty;
import net.modificationstation.stationapi.api.tag.TagKey;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.List;
import java.util.Random;

public class FruitTreeLeavesBlock extends LeavesBlockTemplate {
    public static final BooleanProperty HAS_FRUIT = BooleanProperty.of("has_fruit");
    private static final Random RANDOM = new Random();

    private final FruitTreeVariant variant;

    public FruitTreeLeavesBlock(Identifier identifier, FruitTreeVariant variant) {
        super(identifier, Material.LEAVES);
        this.setDefaultState(this.getDefaultState().with(HAS_FRUIT, true));
        this.variant = variant;
    }

    @Override
    public void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(HAS_FRUIT);
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext context) {
        return getDefaultState().with(HAS_FRUIT, false);
    }

    @Override
    public void afterBreak(World world, PlayerEntity player, int x, int y, int z, int meta) {
        if (player.getHand() != null && player.getHand().isIn(TagKey.of(ItemRegistry.INSTANCE.getKey(), Identifier.of("c:tools/shears")))) {
            Block leavesBlock = switch (variant) {
                case GRAPEFRUIT -> Tropicraft.grapefruitTreeLeaves;
                case LEMON -> Tropicraft.lemonTreeLeaves;
                case ORANGE -> Tropicraft.orangeTreeLeaves;
                case LIME -> Tropicraft.limeTreeLeaves;
                default -> Tropicraft.fruitTreeLeaves;
            };
            
            this.dropStack(world, x, y, z, new ItemStack(leavesBlock.asItem(), 1));
            player.increaseStat(Stats.MINE_BLOCK[this.id], 1);
            return;
        }
        
        super.afterBreak(world, player, x, y, z, meta);
    }
    
    @Override
    public List<ItemStack> getDropList(World world, int x, int y, int z, BlockState state, int meta) {
        if (!state.isOf(this)) {
            return null;
        }

        if (variant == FruitTreeVariant.GENERIC) {
            return null;
        }

        // Fruit Item
        Item fruitItem = switch (variant) {
            case GRAPEFRUIT -> Tropicraft.grapefruit;
            case LEMON -> Tropicraft.lemon;
            case ORANGE -> Tropicraft.orange;
            case LIME -> Tropicraft.lime;
            default -> null;
        };

        if (fruitItem == null) {
            return null;
        }

        // Sapling Item
        Item saplingItem = switch (variant) {
            case GRAPEFRUIT -> Tropicraft.grapefruitTreeSapling.asItem();
            case LEMON -> Tropicraft.lemonTreeSapling.asItem();
            case ORANGE -> Tropicraft.orangeTreeSapling.asItem();
            case LIME -> Tropicraft.limeTreeSapling.asItem();
            default -> null;
        };

        if (saplingItem == null) {
            return null;
        }

        if (state.get(HAS_FRUIT)) {
            // Fruit leaves have a 33% chance of dropping a fruit or a sapling (80% fruit, 20% sapling)
            if (RANDOM.nextInt(3) != 0) {
                return null;
            }
            
            if (RANDOM.nextFloat() < 0.8f) {
                return List.of(new ItemStack(fruitItem));
            } else {
                return List.of(new ItemStack(saplingItem));
            }
        } else {
            // Normal leaves have a 5% chance of dropping a sapling
            if (RANDOM.nextInt(20) == 0) {
                return List.of(new ItemStack(saplingItem));
            }
        }

        return null;
    }

    // Make sure that if we retrun a null drop list the vanilla mechanic doesnt drop the leaves
    @Override
    public int getDroppedItemCount(Random random) {
        return 0;
    }

    @Override
    public int getDroppedItemId(int blockMeta, Random random) {
        return 0;
    }

    @Override
    public boolean isOpaque() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return true;
    }
}
