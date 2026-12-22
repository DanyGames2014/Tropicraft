package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.init.BiomeListener;
import net.danygames2014.tropicraft.world.biome.IntCache;

public class TemperatureBiomeLayer extends BiomeLayer{

    public TemperatureBiomeLayer(BiomeLayer parent) {
        super(0L);
        this.parent = parent;
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int[] ai = this.parent.getArea(x, z, sizeX, sizeZ);
        int[] ai1 = IntCache.get(sizeX * sizeZ);

        for (int i1 = 0; i1 < sizeX * sizeZ; i1++) {
            ai1[i1] = BiomeListener.BY_ID[ai[i1]].getScaledTemperature();
        }

        return ai1;
    }
}
