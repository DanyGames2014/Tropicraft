package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.init.BiomeListener;
import net.danygames2014.tropicraft.world.biome.IntCache;

public class TropicsBeachBiomeLayer extends BiomeLayer{

    public TropicsBeachBiomeLayer(long seed, BiomeLayer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int i1 = x - 1;
        int j1 = z - 1;
        int k1 = sizeX + 2;
        int l1 = sizeZ + 2;
        int[] ai = this.parent.getArea(i1, j1, k1, l1);
        int[] ai1 = IntCache.get(sizeX * sizeZ);

        for (int i2 = 0; i2 < sizeZ; i2++) {
            for (int j2 = 0; j2 < sizeX; j2++) {
                int k3 = ai[j2 + 1 + (i2 + 1) * k1];
                if (k3 == BiomeListener.tropicsOcean.id) {
                    int k2 = ai[j2 + (i2 + 1) * k1];
                    int l2 = ai[j2 + 2 + (i2 + 1) * k1];
                    int i3 = ai[j2 + 1 + (i2) * k1];
                    int j3 = ai[j2 + 1 + (i2 + 2) * k1];
                    if (k2 == BiomeListener.tropicsOcean.id
                                && l2 == BiomeListener.tropicsOcean.id
                                && i3 == BiomeListener.tropicsOcean.id
                                && j3 == BiomeListener.tropicsOcean.id) {
                        ai1[j2 + i2 * sizeX] = k3;
                    } else {
                        ai1[j2 + i2 * sizeX] = BiomeListener.beach.id;
                    }
                } else {
                    ai1[j2 + i2 * sizeX] = k3;
                }
            }
        }

        return ai1;
    }
}
