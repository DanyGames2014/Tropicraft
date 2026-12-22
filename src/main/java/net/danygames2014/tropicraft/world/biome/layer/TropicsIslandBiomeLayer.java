package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.world.biome.IntCache;

public class TropicsIslandBiomeLayer extends BiomeLayer{

    public TropicsIslandBiomeLayer(long seed) {
        super(seed);
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int[] ai = IntCache.get(sizeX * sizeZ);

        for (int i1 = 0; i1 < sizeZ; i1++) {
            for (int j1 = 0; j1 < sizeX; j1++) {
                super.setChunkSeed(x + j1, z + i1);
                ai[j1 + i1 * sizeX] = this.nextInt(10) != 0 ? 60 : 61;
            }
        }

        if (x > -sizeX && x <= 0 && z > -sizeZ && z <= 0) {
            ai[-x + -z * sizeX] = 61;
        }

        return ai;
    }
}
