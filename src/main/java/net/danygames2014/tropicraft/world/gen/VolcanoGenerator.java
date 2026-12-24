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

    private static final int MAX_RADIUS = 29;
    private static final int MIN_RADIUS = 20;
    private static final int CALDERA_CUTOFF = 100;
    public static final int VOLCANO_TOP = 95;
    public static final int VOLCANO_CRUST = 90;
    public static final int LAVA_LEVEL = 80;
    private static final int CRUST_HOLE_CHANCE = 20;
    private final static int OCEAN_HEIGHT_OFFSET = -50;

    public final static int SURFACE_BIOME = 1;
    public final static int OCEAN_BIOME = 2;

    public static final int CHUNK_SIZE_X = 16;
    public static final int CHUNK_SIZE_Z = 16;

    private static final int GRID_SIZE_CHUNKS = 32;
    private static final int MARGIN_CHUNKS = 8;
    private static final int SEARCH_RADIUS_CHUNKS = 2;
    private static final int HEIGHTMAP_SCAN_CAP_Y = 75;
    private static final double CONE_SLOPE_SCALE = 0.5;


    public int[] generate(World world, int chunkX, int chunkZ, int[] blocks) {
        Vec3i volcanoCoords = this.getVolcanoNear(world, chunkX, chunkZ);
        if (volcanoCoords == null) {
            return blocks;
        }

        int height = world.dimension.getHeight();
        int bottomY = world.dimension.getBottomY();
        int[] heightmap = new int[CHUNK_SIZE_X * CHUNK_SIZE_Z];

        for (int x = 0; x < CHUNK_SIZE_X; x++) {
            for (int z = 0; z < CHUNK_SIZE_Z; z++) {
                int columnBase = ((x << 4) | z) * height;
                for (int y = 0; y < height; y++) {
                    int worldY = bottomY + y;
                    int index = columnBase + y;
                    if (blocks[index] == 0 || blocks[index] == Block.WATER.id) {
                        heightmap[x * CHUNK_SIZE_Z + z] = worldY;
                        break;
                    }

                    if (worldY > HEIGHTMAP_SCAN_CAP_Y) {
                        heightmap[x * CHUNK_SIZE_Z + z] = worldY;
                        break;
                    }
                }
            }
        }

        Random rand = new Random(world.getSeed() * (chunkX * 42 + chunkZ * 453));
        int chunkOriginX = chunkX * CHUNK_SIZE_X;
        int chunkOriginZ = chunkZ * CHUNK_SIZE_Z;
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
                    int coneHeight = (int) Math.pow(CONE_SLOPE_SCALE * radiusRemaining, 2.0);
                    if (coneHeight + surfaceY <= CALDERA_CUTOFF) {
                        if (surfaceY + coneHeight > VOLCANO_TOP) {
                            coneHeight = VOLCANO_TOP - surfaceY;
                        }

                        for (int y = 0; y < height; y++) {
                            int worldY = bottomY + y;
                            int index = columnBase + y;
                            if (worldY == bottomY || blocks[index] == Block.BEDROCK.id) {
                                blocks[index] = Block.BEDROCK.id;
                                continue;
                            }
                            if (worldY < surfaceY + coneHeight) {
                                blocks[index] = Tropicraft.chunkOHead.id;
                            }
                        }
                    } else {
                        for (int y = 0; y < height; y++) {
                            int worldY = bottomY + y;
                            int index = columnBase + y;
                            if (worldY == bottomY || blocks[index] == Block.BEDROCK.id) {
                                blocks[index] = Block.BEDROCK.id;
                                continue;
                            }
                            if (worldY == VOLCANO_CRUST && rand.nextInt(CRUST_HOLE_CHANCE) != 0) {
                                blocks[index] = Tropicraft.chunkOHead.id;
                            } else if (worldY < LAVA_LEVEL) {
                                blocks[index] = Block.LAVA.id;
                            } else {
                                blocks[index] = 0;
                            }
                        }
                    }
                }
            }
        }

        if (volcanoCenterX >= chunkOriginX && volcanoCenterX < chunkOriginX + CHUNK_SIZE_X && volcanoCenterZ >= chunkOriginZ && volcanoCenterZ < chunkOriginZ + CHUNK_SIZE_Z) {
            int localX = volcanoCenterX - chunkOriginX;
            int localZ = volcanoCenterZ - chunkOriginZ;
            int targetY = 1;
            int yIndex = targetY - bottomY;
            if (yIndex >= 0 && yIndex < height) {
                int index = ((localX << 4) | localZ) * height + yIndex;
                blocks[index] = Tropicraft.volcanoBlock.id;
            }
        }

        return blocks;
    }

    public boolean canGenerateVolcanoAt(World world, int chunkX, int chunkZ) {
        int cellX = toCellCoord(chunkX);
        int cellZ = toCellCoord(chunkZ);

        long seed = cellX * 341873128712L + cellZ * 132897987541L + world.getSeed() + 4291726L;
        Random rand = new Random(seed);

        int volcanoChunkX = cellX * GRID_SIZE_CHUNKS + rand.nextInt(GRID_SIZE_CHUNKS - MARGIN_CHUNKS);
        int volcanoChunkZ = cellZ * GRID_SIZE_CHUNKS + rand.nextInt(GRID_SIZE_CHUNKS - MARGIN_CHUNKS);

        if (chunkX != volcanoChunkX || chunkZ != volcanoChunkZ) {
            return false;
        }

        int blockX = chunkX * CHUNK_SIZE_X + (CHUNK_SIZE_X / 2);
        int blockZ = chunkZ * CHUNK_SIZE_Z + (CHUNK_SIZE_Z / 2);

        Biome biome = world.dimension.biomeSource.getBiome(blockX, blockZ);
        return volcanoSpawnBiomes.contains(biome);
    }

    public Vec3i getVolcanoNear(World world, int centerChunkX, int centerChunkZ) {
        for (int chunkX = centerChunkX - SEARCH_RADIUS_CHUNKS; chunkX <= centerChunkX + SEARCH_RADIUS_CHUNKS; chunkX++) {
            for (int chunkZ = centerChunkZ - SEARCH_RADIUS_CHUNKS; chunkZ <= centerChunkZ + SEARCH_RADIUS_CHUNKS; chunkZ++) {
                if (this.canGenerateVolcanoAt(world, chunkX, chunkZ)) {
                    int cellX = toCellCoord(chunkX);
                    int cellZ = toCellCoord(chunkZ);

                    long seed = cellX * 341873128712L + cellZ * 132897987541L + world.getSeed() + 4291726L;

                    Random rand = new Random(seed);
                    int radius = rand.nextInt(MAX_RADIUS - MIN_RADIUS + 1) + MIN_RADIUS;
                    return new Vec3i(
                            chunkX * CHUNK_SIZE_X + (CHUNK_SIZE_X / 2),
                            radius,
                            chunkZ * CHUNK_SIZE_Z + (CHUNK_SIZE_Z / 2)
                    );
                }
            }
        }
        return null;
    }

    private static int toCellCoord(int chunkCoord) {
        return chunkCoord < 0 ? (chunkCoord - (GRID_SIZE_CHUNKS - 1)) / GRID_SIZE_CHUNKS : chunkCoord / GRID_SIZE_CHUNKS;
    }

    public static int getHeightOffsetForBiome(int biome) {
        return biome == SURFACE_BIOME ? 0 : OCEAN_HEIGHT_OFFSET;
    }
}
