package net.danygames2014.tropicraft.world.biome.layer;

import net.danygames2014.tropicraft.world.biome.IntCache;

public class VoronoiZoomBiomeLayer extends BiomeLayer{

    public VoronoiZoomBiomeLayer(long seed, BiomeLayer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getArea(int x, int z, int sizeX, int sizeZ) {
        x -= 2;
        z -= 2;
        int i5 = 2;
        int j6 = 1 << i5;
        int k7 = x >> i5;
        int l8 = z >> i5;
        int m9 = (sizeX >> i5) + 3;
        int n10 = (sizeZ >> i5) + 3;
        int[] is = this.parent.getArea(k7, l8, m9, n10);
        int o12 = m9 << i5;
        int p13 = n10 << i5;
        int[] js = IntCache.get(o12 * p13);

        for(int q = 0; q < n10 - 1; ++q) {
            int r = is[q * m9];
            int t = is[(q + 1) * m9];

            for(int u = 0; u < m9 - 1; ++u) {
                double d = (double)j6 * 0.9;
                this.setChunkSeed((long) (u + k7) << i5, (long) (q + l8) << i5);
                double e = ((double)this.nextInt(1024) / (double)1024.0F - (double)0.5F) * d;
                double f = ((double)this.nextInt(1024) / (double)1024.0F - (double)0.5F) * d;
                this.setChunkSeed((long) (u + k7 + 1) << i5, (long) (q + l8) << i5);
                double g = ((double)this.nextInt(1024) / (double)1024.0F - (double)0.5F) * d + (double)j6;
                double h = ((double)this.nextInt(1024) / (double)1024.0F - (double)0.5F) * d;
                this.setChunkSeed((long) (u + k7) << i5, (long) (q + l8 + 1) << i5);
                double i26 = ((double)this.nextInt(1024) / (double)1024.0F - (double)0.5F) * d;
                double j27 = ((double)this.nextInt(1024) / (double)1024.0F - (double)0.5F) * d + (double)j6;
                this.setChunkSeed((long) (u + k7 + 1) << i5, (long) (q + l8 + 1) << i5);
                double k28 = ((double)this.nextInt(1024) / (double)1024.0F - (double)0.5F) * d + (double)j6;
                double l29 = ((double)this.nextInt(1024) / (double)1024.0F - (double)0.5F) * d + (double)j6;
                int v = is[u + 1 + (q) * m9];
                int w = is[u + 1 + (q + 1) * m9];

                for(int x32 = 0; x32 < j6; ++x32) {
                    int y = ((q << i5) + x32) * o12 + (u << i5);

                    for(int z34 = 0; z34 < j6; ++z34) {
                        double m35 = ((double)x32 - f) * ((double)x32 - f) + ((double)z34 - e) * ((double)z34 - e);
                        double n36 = ((double)x32 - h) * ((double)x32 - h) + ((double)z34 - g) * ((double)z34 - g);
                        double o37 = ((double)x32 - j27) * ((double)x32 - j27) + ((double)z34 - i26) * ((double)z34 - i26);
                        double p38 = ((double)x32 - l29) * ((double)x32 - l29) + ((double)z34 - k28) * ((double)z34 - k28);
                        if (m35 < n36 && m35 < o37 && m35 < p38) {
                            js[y++] = r;
                        } else if (n36 < m35 && n36 < o37 && n36 < p38) {
                            js[y++] = v;
                        } else if (o37 < m35 && o37 < n36 && o37 < p38) {
                            js[y++] = t;
                        } else {
                            js[y++] = w;
                        }
                    }
                }

                r = v;
                t = w;
            }
        }

        int[] ks = IntCache.get(sizeX * sizeZ);

        for(int s = 0; s < sizeZ; ++s) {
            System.arraycopy(js, (s + (z & (j6 - 1))) * (m9 << i5) + (x & (j6 - 1)), ks, s * sizeX, sizeX);
        }

        return ks;
    }
}
