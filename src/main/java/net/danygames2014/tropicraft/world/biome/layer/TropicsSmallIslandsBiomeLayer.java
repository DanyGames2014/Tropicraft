package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.init.BiomeListener;
import net.danygames2014.tropicraft.world.biome.IntCache;

public class TropicsSmallIslandsBiomeLayer extends BiomeLayer{

    public TropicsSmallIslandsBiomeLayer(long seed, BiomeLayer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int var5 = x - 1;
        int var6 = z - 1;
        int var7 = sizeX + 2;
        int var8 = sizeZ + 2;
        int[] var9 = this.parent.getArea(var5, var6, var7, var8);
        int[] var10 = IntCache.get(sizeX * sizeZ);

        for (int var11 = 0; var11 < sizeZ; var11++) {
            for (int var12 = 0; var12 < sizeX; var12++) {
                int var13 = var9[var12 + (var11) * var7];
                int var14 = var9[var12 + 2 + (var11) * var7];
                int var15 = var9[var12 + (var11 + 2) * var7];
                int var16 = var9[var12 + 2 + (var11 + 2) * var7];
                int var17 = var9[var12 + 1 + (var11 + 1) * var7];
                this.setChunkSeed(var12 + x, var11 + z);
                if (var17 != 60 || var13 != 60 || var14 != 60 || var15 != 60 || var16 != 60 || this.nextInt(300) != 0 && this.nextInt(350) != 0 && this.nextInt(450) != 0) {
                    var10[var12 + var11 * sizeX] = var17;
                } else {
                    var10[var12 + var11 * sizeX] = 61 + this.nextInt(4);
                }
            }
        }

        return var10;
    }
}
