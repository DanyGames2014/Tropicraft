package net.danygames2014.tropicraft.world.gen;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.init.BiomeListener;
import net.minecraft.block.Block;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.List;
import java.util.Random;

public class VolcanoGenerator {
    public static List volcanoSpawnBiomes = List.of(BiomeListener.rainforestPlains, BiomeListener.tropics);

    public int[] generate(World world, int chunkX, int chunkZ, int[] blocks) {
        Vec3i volcanoCoords = this.getVolcanoNear(world, chunkX, chunkZ);
        if (volcanoCoords == null) {
            return blocks;
        }

        int height = world.dimension.getHeight();
        int bottomY = world.dimension.getBottomY();
        int[] heightmap = new int[256];

        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int columnBase = ((x << 4) | z) * height;
                for (int y = 0; y < height; y++) {
                    int worldY = bottomY + y;
                    int index = columnBase + y;
                    if (blocks[index] == 0 || blocks[index] == Block.WATER.id) {
                        heightmap[x * 16 + z] = worldY;
                        break;
                    }

                    if (worldY > 75) {
                        heightmap[x * 16 + z] = worldY;
                        break;
                    }
                }
            }
        }

        Random rand = new Random(world.getSeed() * (chunkX * 42 + chunkZ * 453));
        int chunkOriginX = chunkX * 16;
        int chunkOriginZ = chunkZ * 16;
        int volcanoCenterX = volcanoCoords.x;
        int volcanoCenterZ = volcanoCoords.z;
        int radius = volcanoCoords.y;

        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int worldX = x + chunkOriginX;
                int worldZ = z + chunkOriginZ;
                double distance = Math.sqrt(Math.pow(worldX - volcanoCenterX, 2.0) + Math.pow(worldZ - volcanoCenterZ, 2.0));
                int surfaceY = heightmap[x * 16 + z];
                int columnBase = ((x << 4) | z) * height;
                if (distance < radius) {
                    double radiusRemaining = radius - distance;
                    int coneHeight = (int) Math.pow(0.5 * radiusRemaining, 2.0);
                    if (coneHeight + surfaceY <= 100) {
                        if (surfaceY + coneHeight > 95) {
                            coneHeight = 95 - surfaceY;
                        }

                        for (int y = 0; y < height; y++) {
                            int worldY = bottomY + y;
                            int index = columnBase + y;
                            if (worldY < surfaceY + coneHeight) {
                                blocks[index] = Tropicraft.chunkOHead.id;
                            }
                        }
                    } else {
                        for (int y = 0; y < height; y++) {
                            int worldY = bottomY + y;
                            int index = columnBase + y;
                            if (worldY == 90 && rand.nextInt(20) != 0) {
                                blocks[index] = Tropicraft.chunkOHead.id;
                            } else if (worldY < 80) {
                                blocks[index] = Block.LAVA.id;
                            } else {
                                blocks[index] = 0;
                            }
                        }
                    }
                }
            }
        }
        return blocks;
    }

    public boolean canGenerateVolcanoAt(World world, int chunkX, int chunkZ) {
        final int gridSizeChunks = 32;
        final int marginChunks = 8;

        int targetChunkX = chunkX;
        int targetChunkZ = chunkZ;

        if (chunkX < 0) {
            chunkX -= gridSizeChunks - 1;
        }

        if (chunkZ < 0) {
            chunkZ -= gridSizeChunks - 1;
        }

        int cellX = chunkX / gridSizeChunks;
        int cellZ = chunkZ / gridSizeChunks;

        long seed = cellX * 341873128712L + cellZ * 132897987541L + world.getSeed() + 4291726L;
        Random rand = new Random(seed);

        int volcanoChunkX = cellX * gridSizeChunks + rand.nextInt(gridSizeChunks - marginChunks);
        int volcanoChunkZ = cellZ * gridSizeChunks + rand.nextInt(gridSizeChunks - marginChunks);

        if (targetChunkX != volcanoChunkX || targetChunkZ != volcanoChunkZ) {
            return false;
        }

        int blockX = targetChunkX * 16 + 8;
        int blockZ = targetChunkZ * 16 + 8;

        Biome biome = world.dimension.biomeSource.getBiome(blockX, blockZ);
        return volcanoSpawnBiomes.contains(biome);
    }

    public Vec3i getVolcanoNear(World world, int centerChunkX, int centerChunkZ) {
        final int searchRadiusChunks = 2;
        for (int chunkX = centerChunkX - searchRadiusChunks; chunkX <= centerChunkX + searchRadiusChunks; chunkX++) {
            for (int chunkZ = centerChunkZ - searchRadiusChunks; chunkZ <= centerChunkZ + searchRadiusChunks; chunkZ++) {
                if (this.canGenerateVolcanoAt(world, chunkX, chunkZ)) {
                    int cellX = chunkX < 0 ? (chunkX - 31) / 32 : chunkX / 32;
                    int cellZ = chunkZ < 0 ? (chunkZ - 31) / 32 : chunkZ / 32;

                    long seed = cellX * 341873128712L + cellZ * 132897987541L + world.getSeed() + 4291726L;

                    Random rand = new Random(seed);
                    int radius = rand.nextInt(10) + 20;
                    return new Vec3i(chunkX * 16 + 8, radius, chunkZ * 16 + 8);
                }
            }
        }
        return null;
    }
}
