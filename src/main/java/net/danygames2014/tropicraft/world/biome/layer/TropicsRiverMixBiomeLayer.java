package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.init.BiomeListener;
import net.danygames2014.tropicraft.world.biome.IntCache;

public class TropicsRiverMixBiomeLayer extends BiomeLayer{
    private BiomeLayer layer;
    private BiomeLayer river;
    public TropicsRiverMixBiomeLayer(Long seed, BiomeLayer layer, BiomeLayer river) {
        super(seed);
        this.layer = layer;
        this.river = river;
    }

    @Override
    public void setWorldSeed(long worldSeed) {
        this.layer.setWorldSeed(worldSeed);
        this.river.setWorldSeed(worldSeed);
        super.setWorldSeed(worldSeed);
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int[] ai = this.parent.getArea(x, z, sizeX, sizeZ);
        int[] ai1 = this.river.getArea(x, z, sizeX, sizeZ);
        int[] ai2 = IntCache.get(sizeX * sizeZ);

        for (int i1 = 0; i1 < sizeX * sizeZ; i1++) {
            if (ai[i1] == 60) {
                ai2[i1] = ai[i1];
            } else if (ai1[i1] >= 0) {
                ai2[i1] = ai1[i1];
            } else {
                ai2[i1] = ai[i1];
            }
        }

        return ai2;
    }
}
