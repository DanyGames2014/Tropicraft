package net.danygames2014.tropicraft.world.chunk;

import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.modificationstation.stationapi.impl.world.chunk.ChunkSection;
import net.modificationstation.stationapi.impl.world.chunk.FlattenedChunk;

public class TropicsFlattenedChunk extends FlattenedChunk {
    public TropicsFlattenedChunk(World world, int xPos, int zPos) {
        super(world, xPos, zPos);
    }

    public void fromLegacy(int[] tiles, int bottomY, int height) {
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int colBase = ((x << 4) | z) * height;
                for (int yOff = 0; yOff < height; yOff++) {
                    int id = tiles[colBase + yOff];
                    if (id == 0 || id >= Block.BLOCKS.length) continue;
                    int worldY = bottomY + yOff;
                    ChunkSection section = getOrCreateSection(worldY, true);
                    if (section == null) continue;
                    section.setBlockState(x, worldY & 15, z, Block.BLOCKS[id].getDefaultState());
                }
            }
        }
    }
}
