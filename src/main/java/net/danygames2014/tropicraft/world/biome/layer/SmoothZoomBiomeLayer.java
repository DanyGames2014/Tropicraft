package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.world.biome.IntCache;

public class SmoothZoomBiomeLayer extends BiomeLayer{
    public SmoothZoomBiomeLayer(long seed, BiomeLayer parent) {
        super(seed);
        this.parent = parent;
    }

    public static BiomeLayer zoom(long l, BiomeLayer layer, int i) {
        BiomeLayer obj = layer;

        for (int j = 0; j < i; j++) {
            obj = new SmoothZoomBiomeLayer(l + j, obj);
        }

        return obj;
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int i1 = x >> 1;
        int j1 = z >> 1;
        int k1 = (sizeX >> 1) + 3;
        int l1 = (sizeZ >> 1) + 3;
        int[] ai = this.parent.getArea(i1, j1, k1, l1);
        int[] ai1 = IntCache.get(k1 * 2 * l1 * 2);
        int i2 = k1 << 1;

        for (int j2 = 0; j2 < l1 - 1; j2++) {
            int k2 = j2 << 1;
            int i3 = k2 * i2;
            int j3 = ai[j2 * k1];
            int k3 = ai[(j2 + 1) * k1];

            for (int l3 = 0; l3 < k1 - 1; l3++) {
                this.setChunkSeed((long) l3 + i1 << 1, (long) j2 + j1 << 1);
                int i4 = ai[l3 + 1 + (j2) * k1];
                int j4 = ai[l3 + 1 + (j2 + 1) * k1];
                ai1[i3] = j3;
                ai1[i3++ + i2] = j3 + (k3 - j3) * this.nextInt(256) / 256;
                ai1[i3] = j3 + (i4 - j3) * this.nextInt(256) / 256;
                int k4 = j3 + (i4 - j3) * this.nextInt(256) / 256;
                int l4 = k3 + (j4 - k3) * this.nextInt(256) / 256;
                ai1[i3++ + i2] = k4 + (l4 - k4) * this.nextInt(256) / 256;
                j3 = i4;
                k3 = j4;
            }
        }

        int[] ai2 = IntCache.get(sizeX * sizeZ);

        for (int l2 = 0; l2 < sizeZ; l2++) {
            System.arraycopy(ai1, (l2 + (z & 1)) * (k1 << 1) + (x & 1), ai2, l2 * sizeX, sizeX);
        }

        return ai2;
    }
}
