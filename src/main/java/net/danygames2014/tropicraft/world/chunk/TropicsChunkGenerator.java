package net.danygames2014.tropicraft.world.chunk;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.util.PerlinNoise;
import net.danygames2014.tropicraft.world.biome.TropicraftBiome;
import net.danygames2014.tropicraft.world.biome.source.TropicsBiomeSource;
import net.danygames2014.tropicraft.world.gen.TropicsCaveCarver;
import net.danygames2014.tropicraft.world.gen.VolcanoGenerator;
import net.minecraft.block.Block;
import net.minecraft.client.gui.screen.LoadingDisplay;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSource;
import net.modificationstation.stationapi.api.StationAPI;
import net.modificationstation.stationapi.api.event.world.gen.WorldGenEvent;
import net.modificationstation.stationapi.impl.world.chunk.ChunkSection;
import net.modificationstation.stationapi.impl.world.chunk.FlattenedChunk;

import java.util.Random;

public class TropicsChunkGenerator implements ChunkSource {

    private final Random random;
    private Random modRandom;

    private final PerlinNoise noiseGen1;
    private final PerlinNoise noiseGen2;
    private final PerlinNoise noiseGen3;
    private final PerlinNoise noiseGen4;
    public PerlinNoise noiseGen5;
    public PerlinNoise noiseGen6;

    public VolcanoGenerator volcanoGenerator;
    public TropicsCaveCarver tropicsCaveCarver;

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

    private final int minY;
    private final int maxY;
    private final int height;

    public TropicsChunkGenerator(World world, long seed) {
        this.world = world;
        this.random = new Random(seed);

        this.noiseGen1 = new PerlinNoise(this.random, 16);
        this.noiseGen2 = new PerlinNoise(this.random, 16);
        this.noiseGen3 = new PerlinNoise(this.random, 8);
        this.noiseGen4 = new PerlinNoise(this.random, 4);
        this.noiseGen5 = new PerlinNoise(this.random, 10);
        this.noiseGen6 = new PerlinNoise(this.random, 16);

        this.minY = world.dimension.getBottomY();
        this.maxY = world.dimension.getTopY();
        this.height = world.dimension.getHeight();

        this.volcanoGenerator = new VolcanoGenerator();
        this.tropicsCaveCarver = new TropicsCaveCarver();
    }

    public void buildTerrain(int chunkX, int chunkZ, int[] blocks) {
        int horizontalCells = 4;
        int verticalCells = Math.max(1, (this.height + 7) / 8);
        int seaLevel = 63;
        int noiseSizeX = horizontalCells + 1;
        int noiseSizeY = verticalCells + 1;
        int noiseSizeZ = horizontalCells + 1;
        this.biomesForGeneration = ((TropicsBiomeSource)this.world.dimension.biomeSource).getNoiseBiomes(this.biomesForGeneration, chunkX * 4 - 2, chunkZ * 4 - 2, noiseSizeX + 5, noiseSizeZ + 5);
        this.heightMap = this.generateHeightMap(this.heightMap, chunkX * horizontalCells, 0, chunkZ * horizontalCells, noiseSizeX, noiseSizeY, noiseSizeZ);

        for(int cellX = 0; cellX < horizontalCells; ++cellX) {
            for(int cellZ = 0; cellZ < horizontalCells; ++cellZ) {
                for(int cellY = 0; cellY < verticalCells; ++cellY) {
                    double d = 0.125D;
                    double e = this.heightMap[((cellX) * noiseSizeZ + cellZ) * noiseSizeY + cellY];
                    double f = this.heightMap[((cellX) * noiseSizeZ + cellZ + 1) * noiseSizeY + cellY];
                    double g = this.heightMap[((cellX + 1) * noiseSizeZ + cellZ) * noiseSizeY + cellY];
                    double h = this.heightMap[((cellX + 1) * noiseSizeZ + cellZ + 1) * noiseSizeY + cellY];
                    double i18 = (this.heightMap[((cellX) * noiseSizeZ + cellZ) * noiseSizeY + cellY + 1] - e) * d;
                    double j19 = (this.heightMap[((cellX) * noiseSizeZ + cellZ + 1) * noiseSizeY + cellY + 1] - f) * d;
                    double k20 = (this.heightMap[((cellX + 1) * noiseSizeZ + cellZ) * noiseSizeY + cellY + 1] - g) * d;
                    double l21 = (this.heightMap[((cellX + 1) * noiseSizeZ + cellZ + 1) * noiseSizeY + cellY + 1] - h) * d;

                    int maxSubY = Math.min(8, this.height - cellY * 8);
                    for(int subY = 0; subY < maxSubY; ++subY) {
                        double m23 = 0.25D;
                        double n24 = e;
                        double o25 = f;
                        double p26 = (g - e) * m23;
                        double q27 = (h - f) * m23;

                        int yOffset = cellY * 8 + subY;
                        int worldY = this.minY + yOffset;

                        for(int subX = 0; subX < 4; ++subX) {
                            double r31 = 0.25F;
                            double t33 = (o25 - n24) * r31;
                            double s32 = n24 - t33;

                            int x = cellX * 4 + subX;
                            for(int subZ = 0; subZ < 4; ++subZ) {
                                int z = cellZ * 4 + subZ;
                                int index = ((x << 4) | z) * this.height + yOffset;
                                if ((s32 += t33) > (double)0.0F) {
                                    blocks[index] = Block.STONE.id;
                                } else if (worldY < seaLevel) {
                                    blocks[index] = Tropicraft.tropicsWaterStillLiquidBlock.id;
                                } else {
                                    blocks[index] = 0;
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
        int depth = -1;
//        water = Block.WATER.id;
//        water = mod_tropicraft.waterStillTropics.id;
        boolean isBeach = false;
        int seaLevel = 63;

        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                TropicraftBiome biome = (TropicraftBiome) biomes[z + x * 16];
                int surfaceBlock = biome.surfaceBlock.id;
                int fillerBlock = biome.soilBlock.id;
                int beachSurfaceBlock = biome.beachTopBlock.id;
                int beachFillerBlock = biome.beachFillerBlock.id;
                int sandDepth = this.random.nextInt(2) + 2;
                int columnBase = ((x << 4) | z) * this.height;

                for (int yOffset = this.height - 1; yOffset >= 0; yOffset--) {
                    int worldY = this.minY + yOffset;
                    int index = columnBase + yOffset;
                    int block = blocks[index];
                    if (yOffset == 0) {
                        blocks[index] = Block.BEDROCK.id;
                    } else if (block == 0 || block == Tropicraft.tropicsWaterStillLiquidBlock.id) {
                        depth = 0;
                    } else if (depth >= 0 && depth < 5) {
                        int blockUsed;
                        if (depth == 0 && worldY < seaLevel + 3) {
                            isBeach = true;
                        }

                        if (isBeach) {
                            if (beachSurfaceBlock != Block.SAND.id) {
                                if (depth == 0) {
                                    blockUsed = beachSurfaceBlock;
                                } else {
                                    blockUsed = beachFillerBlock;
                                }
                            } else if (depth < sandDepth) {
                                blockUsed = beachSurfaceBlock;
                            } else {
                                blockUsed = beachFillerBlock;
                            }
                        } else if (surfaceBlock != Block.SAND.id) {
                            if (depth == 0) {
                                blockUsed = surfaceBlock;
                            } else {
                                blockUsed = fillerBlock;
                            }
                        } else if (depth < sandDepth) {
                            blockUsed = surfaceBlock;
                        } else {
                            blockUsed = fillerBlock;
                        }

                        blocks[index] = blockUsed;
                        depth++;
                    } else {
                        isBeach = false;
                        depth = -1;
                    }
                }

                depth = -1;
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
        this.noise5 = this.noiseGen5.getRegion(this.noise5, x, z, sizeX, sizeZ, 1.121, 1.121, 0.5);
        this.noise6 = this.noiseGen6.getRegion(this.noise6, x, z, sizeX, sizeZ, 200.0, 200.0, 0.5);
        this.noise3 = this.noiseGen3.getRegion(this.noise3, x, y, z, sizeX, sizeY, sizeZ, d / 80.0, e / 30.0, d / 80.0);
        this.noise1 = this.noiseGen1.getRegion(this.noise1, x, y, z, sizeX, sizeY, sizeZ, d, e / 20.0, d);
        this.noise2 = this.noiseGen2.getRegion(this.noise2, x, y, z, sizeX, sizeY, sizeZ, d, e, d);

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
                double f23 = this.noise6[l14] / 8000.0D;
                if (f23 < 0.0D) {
                    f23 = -f23 * 0.3;
                }

                f23 = f23 * 3.0D - 2.0D;
                if (f23 < 0.0D) {
                    f23 /= 2.0D;
                    if (f23 < -1.0D) {
                        f23 = -1.0D;
                    }

                    f23 /= 1.4;
                    f23 /= 2.0D;
                } else {
                    if (f23 > 1.0D) {
                        f23 = 1.0D;
                    }

                    f23 /= 8.0D;
                }

                ++l14;

                for(int r = 0; r < sizeY; ++r) {
                    double sampleY = (this.minY + r * 8.0D - this.minY) / 8.0D;

                    double g28 = h18 + f23 * 0.2D;
                    double h29 = g17;
                    g28 = g28 * (this.height / 128.0D);
                    double i30 = 8.5D + g28 * 4.0D;
                    double k32 = (sampleY - i30) * 12.0D / h29;
                    if (k32 < (double)0.0F) {
                        k32 *= 4.0F;
                    }

                    double l33 = this.noise1[k13] / (double)512.0F;
                    double m34 = this.noise2[k13] / (double)512.0F;
                    double n35 = (this.noise3[k13] / (double)10.0F + (double)1.0F) / (double)2.0F;

                    double j31;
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
        int[] bs = new int[16 * 16 * this.height];
        this.buildTerrain(chunkX, chunkZ, bs);
        this.biomesForGeneration = ((TropicsBiomeSource)this.world.dimension.biomeSource).getBiomes(this.biomesForGeneration, chunkX * 16, chunkZ * 16, 16, 16);
        this.buildSurfaces(chunkX, chunkZ, bs, this.biomesForGeneration);
        this.volcanoGenerator.generate(world, chunkX, chunkZ, bs);
        this.tropicsCaveCarver.carve(this, this.world, chunkX, chunkZ, bs);
        TropicsFlattenedChunk chunk = new TropicsFlattenedChunk(world, chunkX, chunkZ);
        chunk.fromLegacy(bs, this.minY, this.height);
        chunk.populateHeightMap();
        return chunk;
    }

    @Override
    public Chunk loadChunk(int chunkX, int chunkZ) {
        return this.getChunk(chunkX, chunkZ);
    }

    @Override
    public void decorate(ChunkSource source, int chunkX, int chunkZ) {
        int blockX = chunkX * 16;
        int blockZ = chunkZ * 16;
        if (modRandom == null)
            modRandom = new Random();
        modRandom.setSeed(world.getSeed());
        long xRandomMultiplier = (modRandom.nextLong() / 2L) * 2L + 1L;
        long zRandomMultiplier = (modRandom.nextLong() / 2L) * 2L + 1L;
        modRandom.setSeed((long) chunkX * xRandomMultiplier + (long) chunkZ * zRandomMultiplier ^ world.getSeed());
        StationAPI.EVENT_BUS.post(
                WorldGenEvent.ChunkDecoration.builder()
                        .world(world)
                        .worldSource(this)
                        .biome(world.method_1781().getBiome(blockX + 16, blockZ + 16))
                        .x(blockX).z(blockZ)
                        .random(modRandom)
                        .build()
        );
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
