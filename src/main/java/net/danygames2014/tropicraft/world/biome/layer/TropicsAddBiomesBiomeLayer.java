package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.init.BiomeListener;
import net.danygames2014.tropicraft.world.biome.IntCache;

public class TropicsAddBiomesBiomeLayer extends BiomeLayer{

    int[] biomes = new int[] {BiomeListener.tropics.id, BiomeListener.rainforestPlains.id};

    public TropicsAddBiomesBiomeLayer(long seed, BiomeLayer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int[] ai = this.parent.getArea(x, z, sizeX, sizeZ);
        int[] ai1 = IntCache.get(sizeX * sizeZ);

        for (int i2 = 0; i2 < sizeZ; i2++) {
            for (int j2 = 0; j2 < sizeX; j2++) {
                this.setChunkSeed(j2 + x, i2 + z);
                int k2 = ai[j2 + i2 * sizeX];
                if (k2 != 60) {
                    if (this.nextInt(3) == 0) {
                        ai1[j2 + i2 * sizeX] = BiomeListener.rainforestPlains.id;
                    } else {
                        ai1[j2 + i2 * sizeX] = BiomeListener.tropics.id;
                    }
                } else {
                    ai1[j2 + i2 * sizeX] = BiomeListener.tropicsOcean.id;
                }
            }
        }

        return ai1;
    }
}
