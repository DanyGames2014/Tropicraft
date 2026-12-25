package net.danygames2014.tropicraft.block;

import net.danygames2014.tropicraft.init.TextureListener;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.template.block.TemplateStillLiquidBlock;
import net.modificationstation.stationapi.api.util.Identifier;

public class TropicsWaterStillLiquidBlock extends TemplateStillLiquidBlock {
    public TropicsWaterStillLiquidBlock(Identifier identifier) {
        super(identifier, Material.WATER);
    }

    @Override
    public int getTexture(int side, int meta) {
        if (meta == 0 && (side == 0 || side == 1)) {
            return TextureListener.tropicsWaterStill;
        }

        return super.getTexture(side, meta);
    }

    @Override
    public int getTexture(int side) {
        if (side == 0 || side == 1) {
            return TextureListener.tropicsWaterStill;
        }

        return TextureListener.tropicsWaterFlowing;
    }
}
