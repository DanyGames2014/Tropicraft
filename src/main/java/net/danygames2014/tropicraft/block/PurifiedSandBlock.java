package net.danygames2014.tropicraft.block;

import net.danygames2014.tropicraft.entity.TropicraftFallingBlockEntity;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.template.block.TemplateSandBlock;
import net.modificationstation.stationapi.api.util.Identifier;

public class PurifiedSandBlock extends TemplateSandBlock {
    public PurifiedSandBlock(Identifier identifier, int textureId) {
        super(identifier, textureId);
    }

    @Override
    public void processFall(World world, int x, int y, int z) {
        if (canFallThrough(world, x, y - 1, z) && y >= 0) {
            byte var8 = 32;
            if (!fallInstantly && world.isRegionLoaded(x - var8, y - var8, z - var8, x + var8, y + var8, z + var8)) {
                TropicraftFallingBlockEntity fallingBlockEntity = new TropicraftFallingBlockEntity(world, x + 0.5D, y + 0.5D, z + 0.5D, this.id);
                world.spawnEntity(fallingBlockEntity);
            } else {
                world.setBlock(x, y, z, 0);

                while(canFallThrough(world, x, y - 1, z) && y > 0) {
                    --y;
                }

                if (y > 0) {
                    world.setBlock(x, y, z, this.id);
                }
            }
        }
    }
}
