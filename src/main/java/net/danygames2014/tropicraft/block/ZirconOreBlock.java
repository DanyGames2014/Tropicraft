package net.danygames2014.tropicraft.block;

import net.danygames2014.tropicraft.Tropicraft;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.Random;

public class ZirconOreBlock extends TemplateBlock {
    public ZirconOreBlock(Identifier identifier, Material material) {
        super(identifier, material);
    }

    @Override
    public int getDroppedItemId(int blockMeta, Random random) {
        return Tropicraft.zirconCrystal.id;
    }

    @Override
    public int getDroppedItemCount(Random random) {
        return random.nextInt(2) + 2;
    }
}
