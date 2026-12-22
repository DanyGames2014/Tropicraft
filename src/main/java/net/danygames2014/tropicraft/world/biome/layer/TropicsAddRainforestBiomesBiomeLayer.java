package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.init.BiomeListener;
import net.danygames2014.tropicraft.world.biome.IntCache;

public class TropicsAddRainforestBiomesBiomeLayer extends BiomeLayer{

    int[] biomes = new int[] {BiomeListener.rainforestPlains.id, BiomeListener.rainforestMountains.id, BiomeListener.rainforestHills.id };

    public TropicsAddRainforestBiomesBiomeLayer(long seed, BiomeLayer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int[] ai = this.parent.getArea(x, z, sizeX, sizeZ);
        int[] ai1 = IntCache.get(sizeX * sizeZ);

        for (int i1 = 0; i1 < sizeZ; i1++) {
            for (int j1 = 0; j1 < sizeX; j1++) {
                this.setChunkSeed(j1 + x, i1 + z);
                int k1 = ai[j1 + i1 * sizeX];
                if (k1 == BiomeListener.rainforestPlains.id) {
                    ai1[j1 + i1 * sizeX] = this.biomes[this.nextInt(this.biomes.length)];
                } else {
                    ai1[j1 + i1 * sizeX] = k1;
                }
            }
        }

        return ai1;
    }
}
