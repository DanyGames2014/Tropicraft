package net.danygames2014.tropicraft.block;

import net.danygames2014.tropicraft.Tropicraft;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.Random;

public class AzuriteOreBlock extends TemplateBlock {
    public AzuriteOreBlock(Identifier identifier, Material material) {
        super(identifier, material);
    }

    @Override
    public int getDroppedItemId(int blockMeta, Random random) {
        return Tropicraft.azurite.id;
    }

    @Override
    public int getDroppedItemCount(Random random) {
        return random.nextInt(7) + 5;
    }
}
