package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.world.biome.IntCache;

public class SmoothBiomeLayer extends BiomeLayer{

    public SmoothBiomeLayer(long seed, BiomeLayer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int i = x - 1;
        int j = z - 1;
        int k = sizeX + 2;
        int l = sizeZ + 2;
        int[] is = this.parent.getArea(i, j, k, l);
        int[] js = IntCache.get(sizeX * sizeZ);

        for(int m = 0; m < sizeZ; ++m) {
            for(int n = 0; n < sizeX; ++n) {
                int o = is[n + (m + 1) * k];
                int p = is[n + 2 + (m + 1) * k];
                int q = is[n + 1 + (m) * k];
                int r = is[n + 1 + (m + 2) * k];
                int s = is[n + 1 + (m + 1) * k];
                if (o == p && q == r) {
                    this.setChunkSeed(n + x, m + z);
                    if (this.nextInt(2) == 0) {
                        s = o;
                    } else {
                        s = q;
                    }
                } else {
                    if (o == p) {
                        s = o;
                    }

                    if (q == r) {
                        s = q;
                    }
                }

                js[n + m * sizeX] = s;
            }
        }

        return js;
    }
}
