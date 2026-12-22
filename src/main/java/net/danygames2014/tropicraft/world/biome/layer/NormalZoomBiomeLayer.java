package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.world.biome.IntCache;

public class NormalZoomBiomeLayer extends BiomeLayer{

    public NormalZoomBiomeLayer(long seed, BiomeLayer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        int i = x >> 1;
        int j = z >> 1;
        int k = (sizeX >> 1) + 3;
        int l = (sizeZ >> 1) + 3;
        int[] is = this.parent.getArea(i, j, k, l);
        int[] js = IntCache.get(k * 2 * l * 2);
        int m = k << 1;

        for(int n = 0; n < l - 1; ++n) {
            int o = n << 1;
            int q = o * m;
            int r = is[(n) * k];
            int s = is[(n + 1) * k];

            for(int t = 0; t < k - 1; ++t) {
                this.setChunkSeed((long) (t + i) << 1, (long) (n + j) << 1);
                int u = is[t + 1 + (n) * k];
                int v = is[t + 1 + (n + 1) * k];
                js[q] = r;
                js[q++ + m] = this.pick(r, s);
                js[q] = this.pick(r, u);
                js[q++ + m] = this.getModeOrRandom(r, u, s, v);
                r = u;
                s = v;
            }
        }

        int[] ks = IntCache.get(sizeX * sizeZ);

        for(int p = 0; p < sizeZ; ++p) {
            System.arraycopy(js, (p + (z & 1)) * (k << 1) + (x & 1), ks, p * sizeX, sizeX);
        }

        return ks;
    }

    protected int pick(int i1, int i2) {
        return this.nextInt(2) == 0 ? i1 : i2;
    }

    protected int getModeOrRandom(int i1, int i2, int i3, int i4) {
        if (i2 == i3 && i3 == i4) {
            return i2;
        } else if (i1 == i2 && i1 == i3) {
            return i1;
        } else if (i1 == i2 && i1 == i4) {
            return i1;
        } else if (i1 == i3 && i1 == i4) {
            return i1;
        } else if (i1 == i2 && i3 != i4) {
            return i1;
        } else if (i1 == i3 && i2 != i4) {
            return i1;
        } else if (i1 == i4 && i2 != i3) {
            return i1;
        } else if (i2 == i1 && i3 != i4) {
            return i2;
        } else if (i2 == i3 && i1 != i4) {
            return i2;
        } else if (i2 == i4 && i1 != i3) {
            return i2;
        } else if (i3 == i1 && i2 != i4) {
            return i3;
        } else if (i3 == i2 && i1 != i4) {
            return i3;
        } else if (i3 == i4 && i1 != i2) {
            return i3;
        } else if (i4 == i1 && i2 != i3) {
            return i3;
        } else if (i4 == i2 && i1 != i3) {
            return i3;
        } else if (i4 == i3 && i1 != i2) {
            return i3;
        } else {
            int i = this.nextInt(4);
            if (i == 0) {
                return i1;
            } else if (i == 1) {
                return i2;
            } else {
                return i == 2 ? i3 : i4;
            }
        }
    }

    public static BiomeLayer zoom(long seed, BiomeLayer layer, int magnification) {
        BiomeLayer layer3 = layer;

        for(int i = 0; i < magnification; ++i) {
            layer3 = new NormalZoomBiomeLayer(seed + (long)i, layer3);
        }

        return layer3;
    }
}
