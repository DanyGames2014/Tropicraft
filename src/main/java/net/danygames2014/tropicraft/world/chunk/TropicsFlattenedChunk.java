package net.danygames2014.tropicraft.world.chunk;

import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.modificationstation.stationapi.impl.world.chunk.ChunkSection;
import net.modificationstation.stationapi.impl.world.chunk.FlattenedChunk;

public class TropicsFlattenedChunk extends FlattenedChunk {
    public TropicsFlattenedChunk(World world, int xPos, int zPos) {
        super(world, xPos, zPos);
    }

    public void fromLegacy(int[] tiles) {
        int mask = (tiles.length >> 8) - 1;
        int offsetZ = mask == 127 ? 7 : net.modificationstation.stationapi.api.util.math.MathHelper.ceilLog2(mask + 1);
        int offsetX = offsetZ + 4;
        int bottom = this.world.getBottomY();
        int id, bx, by, bz;
        for(int i = 0; i < tiles.length; i++) {
            id = tiles[i];
            if (id == 0 || id >= Block.BLOCKS.length) continue;
            by = (i & mask) + bottom;
            ChunkSection section = getOrCreateSection(by, false);
            if (section == null) continue;
            bx = (i >> offsetX) & 15;
            bz = (i >> offsetZ) & 15;
            section.setBlockState(bx, by & 15, bz, Block.BLOCKS[id].getDefaultState());
        }
    }
}
