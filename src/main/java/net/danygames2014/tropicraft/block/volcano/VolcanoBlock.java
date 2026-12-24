package net.danygames2014.tropicraft.block.volcano;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.template.block.TemplateBlockWithEntity;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.List;

public class VolcanoBlock extends TemplateBlockWithEntity {
    public VolcanoBlock(Identifier identifier) {
        super(identifier, Material.STONE);
        this.setUnbreakable();
        this.setResistance(6000000.0F);
    }

    @Override
    protected BlockEntity createBlockEntity() {
        return new VolcanoBlockEntity();
    }

    @Override
    public List<ItemStack> getDropList(World world, int x, int y, int z, BlockState state, int meta) {
        return List.of();
    }
}
