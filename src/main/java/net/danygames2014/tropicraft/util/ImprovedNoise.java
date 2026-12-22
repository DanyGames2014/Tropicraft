package net.danygames2014.tropicraft.util;

import net.minecraft.util.math.noise.NoiseSampler;

import java.util.Random;

public class ImprovedNoise extends NoiseSampler {
    private final int[] permutations;
    public double offsetX;
    public double offsetY;
    public double offsetZ;

    public ImprovedNoise() {
        this(new Random());
    }

    public ImprovedNoise(Random random) {
        this.permutations = new int[512];
        this.offsetX = random.nextDouble() * (double)256.0F;
        this.offsetY = random.nextDouble() * (double)256.0F;
        this.offsetZ = random.nextDouble() * (double)256.0F;

        for(int i = 0; i < 256; this.permutations[i] = i++) {
        }

        for(int var5 = 0; var5 < 256; ++var5) {
            int j = random.nextInt(256 - var5) + var5;
            int k = this.permutations[var5];
            this.permutations[var5] = this.permutations[j];
            this.permutations[j] = k;
            this.permutations[var5 + 256] = this.permutations[var5];
        }

    }

    public final double lerp(double delta, double min, double max) {
        return min + delta * (max - min);
    }

    public final double gradientDot(int hash, double x, double z) {
        int i = hash & 15;
        double d = (double)(1 - ((i & 8) >> 3)) * x;
        double e = i < 4 ? (double)0.0F : (i != 12 && i != 14 ? z : x);
        return ((i & 1) == 0 ? d : -d) + ((i & 2) == 0 ? e : -e);
    }

    public final double gradientDot(int hash, double x, double y, double z) {
        int i = hash & 15;
        double d = i < 8 ? x : y;
        double e = i < 4 ? y : (i != 12 && i != 14 ? z : x);
        return ((i & 1) == 0 ? d : -d) + ((i & 2) == 0 ? e : -e);
    }

    public void add(double[] values, double x, double y, double z, int sizeX, int sizeY, int sizeZ, double scaleX, double scaleY, double scaleZ, double noiseScale) {
        if (sizeY == 1) {
            int var64 = 0;
            int d15 = 0;
            int l16 = 0;
            int m17 = 0;
            double var72 = 0.0F;
            double f22 = 0.0F;
            int s25 = 0;
            double g27 = (double)1.0F / noiseScale;

            for(int v30 = 0; v30 < sizeX; ++v30) {
                double i31 = x + (double)v30 * scaleX + this.offsetX;
                int w33 = (int)i31;
                if (i31 < (double)w33) {
                    --w33;
                }

                int x35 = w33 & 255;
                i31 -= w33;
                double l36 = i31 * i31 * i31 * (i31 * (i31 * (double)6.0F - (double)15.0F) + (double)10.0F);

                for(int y38 = 0; y38 < sizeZ; ++y38) {
                    double n40 = z + (double)y38 * scaleZ + this.offsetZ;
                    int a = (int)n40;
                    if (n40 < (double)a) {
                        --a;
                    }

                    int c = a & 255;
                    n40 -= a;
                    double p46 = n40 * n40 * n40 * (n40 * (n40 * (double)6.0F - (double)15.0F) + (double)10.0F);
                    var64 = this.permutations[x35];
                    d15 = this.permutations[var64] + c;
                    l16 = this.permutations[x35 + 1];
                    m17 = this.permutations[l16] + c;
                    var72 = this.lerp(l36, this.gradientDot(this.permutations[d15], i31, n40), this.gradientDot(this.permutations[m17], i31 - (double)1.0F, 0.0F, n40));
                    f22 = this.lerp(l36, this.gradientDot(this.permutations[d15 + 1], i31, 0.0F, n40 - (double)1.0F), this.gradientDot(this.permutations[m17 + 1], i31 - (double)1.0F, 0.0F, n40 - (double)1.0F));
                    double r48 = this.lerp(p46, var72, f22);
                    int var97 = s25++;
                    values[var97] += r48 * g27;
                }
            }

        } else {
            int j13 = 0;
            double d15 = (double)1.0F / noiseScale;
            int n18 = -1;
            int e19 = 0;
            int p21 = 0;
            int f22 = 0;
            int r24 = 0;
            int s25 = 0;
            int u28 = 0;
            double h29 = 0.0F;
            double i31 = 0.0F;
            double w33 = 0.0F;
            double m37 = 0.0F;

            for(int z39 = 0; z39 < sizeX; ++z39) {
                double o41 = x + (double)z39 * scaleX + this.offsetX;
                int b = (int)o41;
                if (o41 < (double)b) {
                    --b;
                }

                int d45 = b & 255;
                o41 -= b;
                double q47 = o41 * o41 * o41 * (o41 * (o41 * (double)6.0F - (double)15.0F) + (double)10.0F);

                for(int e49 = 0; e49 < sizeZ; ++e49) {
                    double s50 = z + (double)e49 * scaleZ + this.offsetZ;
                    int f51 = (int)s50;
                    if (s50 < (double)f51) {
                        --f51;
                    }

                    int g52 = f51 & 255;
                    s50 -= f51;
                    double t53 = s50 * s50 * s50 * (s50 * (s50 * (double)6.0F - (double)15.0F) + (double)10.0F);

                    for(int h54 = 0; h54 < sizeY; ++h54) {
                        double u55 = y + (double)h54 * scaleY + this.offsetY;
                        int ii = (int)u55;
                        if (u55 < (double)ii) {
                            --ii;
                        }

                        int ij = ii & 255;
                        u55 -= ii;
                        double v58 = u55 * u55 * u55 * (u55 * (u55 * (double)6.0F - (double)15.0F) + (double)10.0F);
                        if (h54 == 0 || ij != n18) {
                            n18 = ij;
                            e19 = this.permutations[d45] + ij;
                            p21 = this.permutations[e19] + g52;
                            f22 = this.permutations[e19 + 1] + g52;
                            r24 = this.permutations[d45 + 1] + ij;
                            s25 = this.permutations[r24] + g52;
                            u28 = this.permutations[r24 + 1] + g52;
                            h29 = this.lerp(q47, this.gradientDot(this.permutations[p21], o41, u55, s50), this.gradientDot(this.permutations[s25], o41 - (double)1.0F, u55, s50));
                            i31 = this.lerp(q47, this.gradientDot(this.permutations[f22], o41, u55 - (double)1.0F, s50), this.gradientDot(this.permutations[u28], o41 - (double)1.0F, u55 - (double)1.0F, s50));
                            w33 = this.lerp(q47, this.gradientDot(this.permutations[p21 + 1], o41, u55, s50 - (double)1.0F), this.gradientDot(this.permutations[s25 + 1], o41 - (double)1.0F, u55, s50 - (double)1.0F));
                            m37 = this.lerp(q47, this.gradientDot(this.permutations[f22 + 1], o41, u55 - (double)1.0F, s50 - (double)1.0F), this.gradientDot(this.permutations[u28 + 1], o41 - (double)1.0F, u55 - (double)1.0F, s50 - (double)1.0F));
                        }

                        double w59 = this.lerp(v58, h29, i31);
                        double x60 = this.lerp(v58, w33, m37);
                        double y61 = this.lerp(t53, w59, x60);
                        int var10001 = j13++;
                        values[var10001] += y61 * d15;
                    }
                }
            }

        }
    }
}
