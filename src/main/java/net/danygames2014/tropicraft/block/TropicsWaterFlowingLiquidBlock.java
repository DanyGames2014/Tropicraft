package net.danygames2014.tropicraft.block;

import net.danygames2014.tropicraft.init.TextureListener;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.template.block.TemplateFlowingLiquidBlock;
import net.modificationstation.stationapi.api.util.Identifier;

public class TropicsWaterFlowingLiquidBlock extends TemplateFlowingLiquidBlock {
    public TropicsWaterFlowingLiquidBlock(Identifier identifier) {
        super(identifier, Material.WATER);
    }

    @Override
    public int getTexture(int side, int meta) {
        if ((meta != 0 || side != 0) && side != 1) {
            return TextureListener.tropicsWaterFlowing;
        }

        return TextureListener.tropicsWaterStill;
    }

    @Override
    public int getTexture(int side) {
        return TextureListener.tropicsWaterStill;
    }
}
