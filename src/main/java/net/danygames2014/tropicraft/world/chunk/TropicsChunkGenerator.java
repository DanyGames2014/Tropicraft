package net.danygames2014.tropicraft.world.chunk;

import net.danygames2014.tropicraft.util.PerlinNoise;
import net.danygames2014.tropicraft.world.biome.TropicraftBiome;
import net.danygames2014.tropicraft.world.biome.source.TropicsBiomeSource;
import net.minecraft.block.Block;
import net.minecraft.client.gui.screen.LoadingDisplay;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSource;
import net.modificationstation.stationapi.impl.world.chunk.ChunkSection;
import net.modificationstation.stationapi.impl.world.chunk.FlattenedChunk;

import java.util.Random;

public class TropicsChunkGenerator implements ChunkSource {

    private Random random;
    private PerlinNoise noiseGen1;
    private PerlinNoise noiseGen2;
    private PerlinNoise noiseGen3;
    private PerlinNoise noiseGen4;
    public PerlinNoise noiseGen5;
    public PerlinNoise noiseGen6;

    private TropicraftBiome[] biomesForGeneration;

    private final World world;
    private double[] heightMap;
    private double[] noiseArray;

    double[] noise1;
    double[] noise2;
    double[] noise3;
    double[] noise5;
    double[] noise6;
    float[] biomeWeights;

    public TropicsChunkGenerator(World world, long seed) {
        this.world = world;
        this.random = new Random(seed);

        this.noiseGen1 = new PerlinNoise(this.random, 16);
        this.noiseGen2 = new PerlinNoise(this.random, 16);
        this.noiseGen3 = new PerlinNoise(this.random, 8);
        this.noiseGen4 = new PerlinNoise(this.random, 4);
        this.noiseGen5 = new PerlinNoise(this.random, 10);
        this.noiseGen6 = new PerlinNoise(this.random, 16);
    }

    public void buildTerrain(int chunkX, int chunkZ, int[] blocks) {
        int i4 = 4;
        int j5 = 16;
        int k6 = 63;
        int l7 = i4 + 1;
        int m8 = 17;
        int n9 = i4 + 1;
        this.biomesForGeneration = ((TropicsBiomeSource)this.world.dimension.biomeSource).getNoiseBiomes(this.biomesForGeneration, chunkX * 4 - 2, chunkZ * 4 - 2, l7 + 5, n9 + 5);
        this.heightMap = this.generateHeightMap(this.heightMap, chunkX * i4, 0, chunkZ * i4, l7, m8, n9);

        for(int o10 = 0; o10 < i4; ++o10) {
            for(int p11 = 0; p11 < i4; ++p11) {
                for(int q12 = 0; q12 < j5; ++q12) {
                    double d = 0.125F;
                    double e = this.heightMap[((o10) * n9 + p11) * m8 + q12];
                    double f = this.heightMap[((o10) * n9 + p11 + 1) * m8 + q12];
                    double g = this.heightMap[((o10 + 1) * n9 + p11) * m8 + q12];
                    double h = this.heightMap[((o10 + 1) * n9 + p11 + 1) * m8 + q12];
                    double i18 = (this.heightMap[((o10) * n9 + p11) * m8 + q12 + 1] - e) * d;
                    double j19 = (this.heightMap[((o10) * n9 + p11 + 1) * m8 + q12 + 1] - f) * d;
                    double k20 = (this.heightMap[((o10 + 1) * n9 + p11) * m8 + q12 + 1] - g) * d;
                    double l21 = (this.heightMap[((o10 + 1) * n9 + p11 + 1) * m8 + q12 + 1] - h) * d;

                    for(int r22 = 0; r22 < 8; ++r22) {
                        double m23 = 0.25F;
                        double n24 = e;
                        double o25 = f;
                        double p26 = (g - e) * m23;
                        double q27 = (h - f) * m23;

                        for(int s28 = 0; s28 < 4; ++s28) {
                            int t29 = (s28 + o10 * 4) << 11 | (p11 * 4) << 7 | (q12 * 8 + r22);
                            int u = 128;
                            t29 -= u;
                            double r31 = 0.25F;
                            double t33 = (o25 - n24) * r31;
                            double s32 = n24 - t33;

                            for(int v = 0; v < 4; ++v) {
                                if ((s32 += t33) > (double)0.0F) {
                                    blocks[t29 += u] = (byte) Block.STONE.id;
                                } else if (q12 * 8 + r22 < k6) {
                                    blocks[t29 += u] = (byte)Block.WATER.id;
                                } else {
                                    blocks[t29 += u] = 0;
                                }
                            }

                            n24 += p26;
                            o25 += q27;
                        }

                        e += i18;
                        f += j19;
                        g += k20;
                        h += l21;
                    }
                }
            }
        }

    }

    public void buildSurfaces(int chunkX, int chunkZ, int[] blocks, Biome[] biomes) {
        int a = -1;
//        water = Block.WATER.id;
//        water = mod_tropicraft.waterStillTropics.id;
        boolean flag = false;
        int k = 63;
        double d = 0.03125;

        for (int l = 0; l < 16; l++) {
            for (int i1 = 0; i1 < 16; i1++) {
                TropicraftBiome biome = (TropicraftBiome) biomes[i1 + l * 16];
                int k1 = -1;
                int top = biome.surfaceBlock.id;
                int filler = biome.soilBlock.id;
                int btop = biome.beachTopBlock.id;
                int bfiller = biome.beachFillerBlock.id;
                boolean bdrop = biome.beachLayerLowered;
                int sandDepth = this.random.nextInt(2) + 2;

                for (int l1 = 127; l1 >= 0; l1--) {
                    int i2 = (i1 * 16 + l) * 128 + l1;
                    int block = blocks[i2];
                    if (l1 <= 0) {
                        blocks[i2] = (byte)Block.BEDROCK.id;
                    } else if (block == 0 || block == (byte)(Block.WATER.id)) {
                        a = 0;
                    } else if (a >= 0 && a < 5) {
                        int blockUsed = (byte)Block.STONE.id;
                        if (a == 0 && l1 < 66) {
                            flag = true;
                        }

                        if (flag) {
                            if (btop != Block.SAND.id) {
                                if (a == 0) {
                                    blockUsed = btop;
                                } else if (a < 5) {
                                    blockUsed = bfiller;
                                }
                            } else if (a < sandDepth) {
                                blockUsed = btop;
                            } else if (a < 5) {
                                blockUsed = bfiller;
                            }
                        } else if (top != Block.SAND.id) {
                            if (a == 0) {
                                blockUsed = top;
                            } else if (a < 5) {
                                blockUsed = filler;
                            }
                        } else if (a < sandDepth) {
                            blockUsed = top;
                        } else if (a < 5) {
                            blockUsed = filler;
                        }

                        blocks[i2] = blockUsed;
                        a++;
                    } else {
                        flag = false;
                        a = -1;
                    }
                }

                a = -1;
            }
        }

    }

    private double[] generateHeightMap(double[] heightMap, int x, int y, int z, int sizeX, int sizeY, int sizeZ) {
        if (heightMap == null) {
            heightMap = new double[sizeX * sizeY * sizeZ];
        }

        if (this.biomeWeights == null) {
            this.biomeWeights = new float[25];

            for(int i8 = -2; i8 <= 2; ++i8) {
                for(int j10 = -2; j10 <= 2; ++j10) {
                    float f11 = 10.0F / MathHelper.sqrt((float)(i8 * i8 + j10 * j10) + 0.2F);
                    this.biomeWeights[i8 + 2 + (j10 + 2) * 5] = f11;
                }
            }
        }

        double d = 684.412;
        double e = 684.412;
        this.noise5 = this.noiseGen5.getRegion(this.noise5, x, z, sizeX, sizeZ, 1.121, 1.121, 0.5F);
        this.noise6 = this.noiseGen6.getRegion(this.noise6, x, z, sizeX, sizeZ, 200.0F, 200.0F, 0.5F);
        this.noise3 = this.noiseGen3.getRegion(this.noise3, x, y, z, sizeX, sizeY, sizeZ, d / (double)80.0F, e / (double)30.0F, d / (double)80.0F);
        this.noise1 = this.noiseGen1.getRegion(this.noise1, x, y, z, sizeX, sizeY, sizeZ, d, e / 20.0, d);
        this.noise2 = this.noiseGen2.getRegion(this.noise2, x, y, z, sizeX, sizeY, sizeZ, d, e, d);
        z = 0;
        x = 0;
        int k13 = 0;
        int l14 = 0;

        for(int m15 = 0; m15 < sizeX; ++m15) {
            for(int n16 = 0; n16 < sizeZ; ++n16) {
                float g17 = 0.0F;
                float h18 = 0.0F;
                float i19 = 0.0F;
                int o20 = 2;
                TropicraftBiome biome21 = this.biomesForGeneration[m15 + 2 + (n16 + 2) * (sizeX + 5)];

                for(int p = -o20; p <= o20; ++p) {
                    for(int q = -o20; q <= o20; ++q) {
                        TropicraftBiome biome25 = this.biomesForGeneration[m15 + p + 2 + (n16 + q + 2) * (sizeX + 5)];
                        float j27 = this.biomeWeights[p + 2 + (q + 2) * 5] / (biome25.baseHeight + 2.0F);
                        if (biome25.baseHeight > biome21.baseHeight) {
                            j27 /= 2.0F;
                        }

                        g17 += biome25.heightVariation * j27;
                        h18 += biome25.baseHeight * j27;
                        i19 += j27;
                    }
                }

                g17 /= i19;
                h18 /= i19;
                g17 = g17 * 0.9F + 0.1F;
                h18 = (h18 * 4.0F - 1.0F) / 8.0F;
                double f23 = this.noise6[l14] / (double)8000.0F;
                if (f23 < (double)0.0F) {
                    f23 = -f23 * 0.3;
                }

                f23 = f23 * (double)3.0F - (double)2.0F;
                if (f23 < (double)0.0F) {
                    f23 /= 2.0F;
                    if (f23 < (double)-1.0F) {
                        f23 = -1.0F;
                    }

                    f23 /= 1.4;
                    f23 /= 2.0F;
                } else {
                    if (f23 > (double)1.0F) {
                        f23 = 1.0F;
                    }

                    f23 /= 8.0F;
                }

                ++l14;

                for(int r = 0; r < sizeY; ++r) {
                    double g28 = h18;
                    double h29 = g17;
                    g28 += f23 * 0.2;
                    g28 = g28 * (double)sizeY / (double)16.0F;
                    double i30 = (double)sizeY / (double)2.0F + g28 * (double)4.0F;
                    double j31 = 0.0F;
                    double k32 = ((double)r - i30) * (double)12.0F * (double)128.0F / (double)128.0F / h29;
                    if (k32 < (double)0.0F) {
                        k32 *= 4.0F;
                    }

                    double l33 = this.noise1[k13] / (double)512.0F;
                    double m34 = this.noise2[k13] / (double)512.0F;
                    double n35 = (this.noise3[k13] / (double)10.0F + (double)1.0F) / (double)2.0F;
                    if (n35 < (double)0.0F) {
                        j31 = l33;
                    } else if (n35 > (double)1.0F) {
                        j31 = m34;
                    } else {
                        j31 = l33 + (m34 - l33) * n35;
                    }

                    j31 -= k32;
                    if (r > sizeY - 4) {
                        double o36 = (float)(r - (sizeY - 4)) / 3.0F;
                        j31 = j31 * ((double)1.0F - o36) + (double)-10.0F * o36;
                    }

                    heightMap[k13] = j31;
                    ++k13;
                }
            }
        }

        return heightMap;
    }

    // Vanilla Overrides
    @Override
    public boolean isChunkLoaded(int x, int z) {
        return true;
    }

    @Override
    public Chunk getChunk(int chunkX, int chunkZ) {
        this.random.setSeed((long)chunkX * 341873128712L + (long)chunkZ * 132897987541L);
        int[] bs = new int[65536];
        this.buildTerrain(chunkX, chunkZ, bs);
        this.biomesForGeneration = ((TropicsBiomeSource)this.world.dimension.biomeSource).getBiomes(this.biomesForGeneration, chunkX * 16, chunkZ * 16, 16, 16);
        this.buildSurfaces(chunkX, chunkZ, bs, this.biomesForGeneration);
        TropicsFlattenedChunk chunk = new TropicsFlattenedChunk(world, chunkX, chunkZ);
        chunk.fromLegacy(bs);
        chunk.populateHeightMap();
        return chunk;
    }

    @Override
    public Chunk loadChunk(int chunkX, int chunkZ) {
        return this.getChunk(chunkX, chunkZ);
    }

    @Override
    public void decorate(ChunkSource source, int x, int z) {

    }

    @Override
    public boolean save(boolean saveEntities, LoadingDisplay display) {
        return true;
    }

    @Override
    public boolean tick() {
        ((TropicsBiomeSource)world.dimension.biomeSource).tick();
        return false;
    }

    @Override
    public boolean canSave() {
        return true;
    }

    @Override
    public String getDebugInfo() {
        return "TropicsChunkGenerator";
    }
}
