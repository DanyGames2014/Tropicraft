package net.danygames2014.tropicraft.util;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.noise.NoiseSampler;

import java.util.Random;

public class PerlinNoise extends NoiseSampler {
    private final ImprovedNoise[] noiseLevels;
    private final int levels;

    public PerlinNoise(Random random, int levels) {
        this.levels = levels;
        this.noiseLevels = new ImprovedNoise[levels];

        for(int i = 0; i < levels; ++i) {
            this.noiseLevels[i] = new ImprovedNoise(random);
        }

    }

    public double[] getRegion(double[] values, int x, int y, int z, int sizeX, int sizeY, int sizeZ, double scaleX, double scaleY, double scaleZ) {
        if (values == null) {
            values = new double[sizeX * sizeY * sizeZ];
        } else {
            for(int i = 0; i < values.length; ++i) {
                values[i] = 0.0F;
            }
        }

        double d = 1.0F;

        for(int j = 0; j < this.levels; ++j) {
            double e = (double)x * d * scaleX;
            double f = (double)y * d * scaleY;
            double g = (double)z * d * scaleZ;
            long l = net.minecraft.util.math.MathHelper.floor(e);
            long m = MathHelper.floor(g);
            e -= (double)l;
            g -= (double)m;
            l %= 16777216L;
            m %= 16777216L;
            e += (double)l;
            g += (double)m;
            this.noiseLevels[j].add(values, e, f, g, sizeX, sizeY, sizeZ, scaleX * d, scaleY * d, scaleZ * d, d);
            d /= 2.0F;
        }

        return values;
    }

    public double[] getRegion(double[] values, int x, int z, int sizeX, int sizeZ, double scaleX, double scaleZ, double scaleExponent) {
        return this.getRegion(values, x, 10, z, sizeX, 1, sizeZ, scaleX, 1.0F, scaleZ);
    }
}
