package net.danygames2014.tropicraft.block;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.block.template.LeavesBlockTemplate;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShearsItem;
import net.minecraft.stat.Stats;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.registry.ItemRegistry;
import net.modificationstation.stationapi.api.tag.TagKey;
import net.modificationstation.stationapi.api.util.Identifier;

public class MahoganyLeavesBlock extends LeavesBlockTemplate {
    public MahoganyLeavesBlock(Identifier identifier) {
        super(identifier, Material.LEAVES);
    }

    @Override
    public void afterBreak(World world, PlayerEntity player, int x, int y, int z, int meta) {
        if (player.getHand() != null && player.getHand().isIn(TagKey.of(ItemRegistry.INSTANCE.getKey(), Identifier.of("c:tools/shears")))) {
            this.dropStack(world, x, y, z, new ItemStack(Tropicraft.mahoganyLeaves, 1));
            player.increaseStat(Stats.MINE_BLOCK[this.id], 1);
            return;
        }

        if (world.random.nextInt(20) == 0) {
            this.dropStack(world, x, y, z, new ItemStack(Tropicraft.mahoganySapling, 1));
        }
    }
}
