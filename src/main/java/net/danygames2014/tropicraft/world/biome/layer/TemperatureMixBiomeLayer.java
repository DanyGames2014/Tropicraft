package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.init.BiomeListener;
import net.danygames2014.tropicraft.world.biome.IntCache;

public class TemperatureMixBiomeLayer extends BiomeLayer{
    private BiomeLayer layer;
    private int i;
    public TemperatureMixBiomeLayer(BiomeLayer layer, BiomeLayer parent, int i) {
        super(0L);
        this.parent = parent;
        this.layer = layer;
        this.i = i;
    }


    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int[] ai = this.parent.getArea(x, z, sizeX, sizeZ);
        int[] ai1 = this.layer.getArea(x, z, sizeX, sizeZ);
        int[] ai2 = IntCache.get(sizeX * sizeZ);

        for (int i1 = 0; i1 < sizeX * sizeZ; i1++) {
            ai2[i1] = ai1[i1] + (BiomeListener.BY_ID[ai[i1]].getScaledTemperature() - ai1[i1]) / (this.i * 2 + 1);
        }

        return ai2;
    }
}
