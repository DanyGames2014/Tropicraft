package net.danygames2014.tropicraft.world.biome.source;

import net.danygames2014.tropicraft.init.BiomeListener;
import net.danygames2014.tropicraft.world.biome.BiomeCache;
import net.danygames2014.tropicraft.world.biome.IntCache;
import net.danygames2014.tropicraft.world.biome.TropicraftBiome;
import net.danygames2014.tropicraft.world.biome.TropicsBiome;
import net.danygames2014.tropicraft.world.biome.layer.BiomeLayer;
import net.danygames2014.tropicraft.world.biome.layer.TropicraftBiomeLayers;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeSource;

import java.util.List;
import java.util.Random;

public class TropicsBiomeSource extends BiomeSource {
    private BiomeLayer noiseBiomes;
    private BiomeLayer biomeIndexLayer;
    private BiomeLayer temperatureLayer;
    private BiomeLayer rainfallLayer;

    private BiomeCache cache = new BiomeCache(this);

    public TropicraftBiome[] field_4195_d;
    public float[] field_40541_b;

    public TropicsBiomeSource(World world) {
        super();
        BiomeLayer[] layers = TropicraftBiomeLayers.getLayers(world.getSeed());
        this.noiseBiomes = layers[0];
        this.biomeIndexLayer = layers[1];
        this.temperatureLayer = layers[2];
        this.rainfallLayer = layers[3];
    }

    public float[] getDownfalls(float[] downfalls, int x, int z, int sizeX, int sizeZ) {
        IntCache.next();
        if (downfalls == null || downfalls.length < sizeX * sizeZ) {
            downfalls = new float[sizeX * sizeZ];
        }

        int[] is = this.biomeIndexLayer.getArea(x, z, sizeX, sizeZ);

        for(int i = 0; i < sizeX * sizeZ; ++i) {
            float f = (float) BiomeListener.BY_ID[is[i]].getScaledDownfall() / 65536.0F;
            if (f > 1.0F) {
                f = 1.0F;
            }

            downfalls[i] = f;
        }

        return downfalls;
    }

    public float adjustTemperatureForHeight(float temperature, int height) {
        return temperature;
    }

    public float[] getTemperatures(float[] temperatures, int x, int z, int sizeX, int sizeZ) {
        IntCache.next();
        if (temperatures == null || temperatures.length < sizeX * sizeZ) {
            temperatures = new float[sizeX * sizeZ];
        }

        int[] is = this.biomeIndexLayer.getArea(x, z, sizeX, sizeZ);

        for(int i = 0; i < sizeX * sizeZ; ++i) {
            float f = (float)BiomeListener.BY_ID[is[i]].getScaledTemperature() / 65536.0F;
            if (f > 1.0F) {
                f = 1.0F;
            }

            temperatures[i] = f;
        }

        return temperatures;
    }

    public TropicraftBiome[] getNoiseBiomes(TropicraftBiome[] noiseBiomes, int x, int z, int sizeX, int sizeZ) {
        IntCache.next();
        if (noiseBiomes == null || noiseBiomes.length < sizeX * sizeZ) {
            noiseBiomes = new TropicraftBiome[sizeX * sizeZ];
        }

        int[] is = this.noiseBiomes.getArea(x, z, sizeX, sizeZ);

        for(int i = 0; i < sizeX * sizeZ; ++i) {
            noiseBiomes[i] = BiomeListener.BY_ID[is[i]];
        }

        return noiseBiomes;
    }

    public Biome[] loadRendererData(int i, int j, int k, int l) {
        if (k == 16 && l == 16 && (i & 15) == 0 && (j & 15) == 0) {
            return this.cache.getBiomes(i, j);
        }

        this.field_4195_d = this.getBiomes(this.field_4195_d, i, j, k, l);
        return this.field_4195_d;
    }

    public TropicraftBiome[] getBiomes(TropicraftBiome[] biomes, int x, int z, int sizeX, int sizeZ) {
        return this.getBiomes(biomes, x, z, sizeX, sizeZ, true);
    }

    public TropicraftBiome[] getBiomes(TropicraftBiome[] biomes, int x, int z, int sizeX, int sizeZ, boolean useCache) {
        IntCache.next();
        if (biomes == null || biomes.length < sizeX * sizeZ) {
            biomes = new TropicraftBiome[sizeX * sizeZ];
        }

        if (useCache && sizeX == 16 && sizeZ == 16 && (x & 15) == 0 && (z & 15) == 0) {
            TropicraftBiome[] biomes7 = this.cache.getBiomes(x, z);
            System.arraycopy(biomes7, 0, biomes, 0, sizeX * sizeZ);
            return biomes;
        } else {
            int[] is = this.biomeIndexLayer.getArea(x, z, sizeX, sizeZ);

            for(int i = 0; i < sizeX * sizeZ; ++i) {
                biomes[i] = BiomeListener.BY_ID[is[i]];
            }

            return biomes;
        }
    }

    public boolean isBiomeWithin(int x, int z, int range, List biomes) {
        int i = (x - range) >> 2;
        int j = (z - range) >> 2;
        int k = (x + range) >> 2;
        int l = (z + range) >> 2;
        int m = k - i + 1;
        int n = l - j + 1;
        int[] is = this.noiseBiomes.getArea(i, j, m, n);

        for(int o = 0; o < m * n; ++o) {
            Biome biome = BiomeListener.BY_ID[is[o]];
            if (!biomes.contains(biome)) {
                return false;
            }
        }

        return true;
    }

    public BlockPos findBiome(int x, int z, int range, List biomes, Random random) {
        int i = (x - range) >> 2;
        int j = (z - range) >> 2;
        int k = (x + range) >> 2;
        int l = (z + range) >> 2;
        int m = k - i + 1;
        int n = l - j + 1;
        int[] is = this.noiseBiomes.getArea(i, j, m, n);
        BlockPos chunkPosition = null;
        int o = 0;

        for(int p = 0; p < is.length; ++p) {
            int q = (i + p % m) << 2;
            int r = (j + p / m) << 2;
            Biome biome = BiomeListener.BY_ID[is[p]];
            if (biomes.contains(biome) && (chunkPosition == null || random.nextInt(o + 1) == 0)) {
                chunkPosition = new BlockPos(q, 0, r);
                ++o;
            }
        }

        return chunkPosition;
    }

    public void tick() {
        this.cache.tick();
    }

    // Vanilla overrides
    @Override
    public Biome[] getBiomesInArea(int x, int z, int width, int depth) {
        return this.getBiomesInArea(null, x, z, width, depth);
    }

    // TODO: check if I need to pass the biomes array or not
    @Override
    public Biome[] getBiomesInArea(Biome[] biomes, int x, int z, int width, int depth) {
        int size = width * depth;

        if (biomes == null || biomes.length < size) {
            biomes = new Biome[size];
        }

        this.temperatureMap = new double[size];
        this.downfallMap = new double[size];
        this.weirdnessMap = new double[size];

        float[] temps = this.getTemperatures(null, x, z, width, depth);
        float[] downfalls = this.getDownfalls(null, x, z, width, depth);
        TropicraftBiome[] resolvedBiomes = this.getBiomes(null, x, z, width, depth);

        for (int i = 0; i < size; i++) {
            biomes[i] = resolvedBiomes[i];
            this.temperatureMap[i] = temps[i];
            this.downfallMap[i] = downfalls[i];
            this.weirdnessMap[i] = 0.0D;
        }

        this.biomes = biomes;
        return biomes;
    }

    @Override
    public Biome getBiome(ChunkPos chunkPos) {
        return this.cache.getBiome(chunkPos.x, chunkPos.z);
    }

    @Override
    public Biome getBiome(int x, int z) {
        return this.cache.getBiome(x, z);
    }

    @Override
    public double getTemperature(int x, int z) {
        TropicraftBiome biome = (TropicraftBiome)this.getBiome(x, z);
        if (biome == null) {
            return 0.0D;
        }

        float scaled = biome.getScaledTemperature() / 65536.0F;
        return Math.min(scaled, 1.0F);
    }
}
