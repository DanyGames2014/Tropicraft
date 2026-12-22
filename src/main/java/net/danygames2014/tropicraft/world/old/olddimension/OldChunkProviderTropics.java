package net.danygames2014.tropicraft.world.old.olddimension;

import net.danygames2014.tropicraft.init.OldBiomeListener;
import net.danygames2014.tropicraft.util.MathHelper;
import net.danygames2014.tropicraft.util.Spline;
import net.danygames2014.tropicraft.world.old.biome.OldTropiBiome;
import net.minecraft.block.Block;
import net.minecraft.client.gui.screen.LoadingDisplay;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSource;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.block.States;
import net.modificationstation.stationapi.impl.world.chunk.ChunkSection;
import net.modificationstation.stationapi.impl.world.chunk.FlattenedChunk;

import java.util.Random;

public class OldChunkProviderTropics implements ChunkSource {
    private final World world;
    private final OldTropicsBiomeSource biomeSource;
    public Random random;

    public Spline heightSpline = new Spline();
    public Spline squashSpline = new Spline();
    public Spline erosionSpline = new Spline();
    public Spline pvSpline = new Spline();

    public OldTropiNoiseSampler2D continentalNoise;
    public OldTropiNoiseSampler2D erosionNoise;
    public OldTropiNoiseSampler2D peaksValleysNoise;
    public OldTropiNoiseSampler2D riverNoise;
    public OldTropiNoiseSampler2D biomeNoise;

    public OldTropiNoiseSampler3D terrainNoise;

    public OldChunkProviderTropics(World world, long seed, OldTropicsDimension tropicsDimension) {
        this.world = world;
        this.biomeSource = (OldTropicsBiomeSource) tropicsDimension.biomeSource;
        this.random = new Random(seed);

        this.continentalNoise = tropicsDimension.continentalNoise;
        this.erosionNoise = tropicsDimension.erosionNoise;
        this.peaksValleysNoise = tropicsDimension.peakValleyNoise;
        this.riverNoise = tropicsDimension.riverNoise;
        this.biomeNoise = tropicsDimension.biomeNoise;

        this.terrainNoise = tropicsDimension.terrainNoise;

        initSplines();
    }

    public void initSplines() {
        // Height Spline
        // Sea Level is 64

        // 1.0 to 0.0: Landmass
        heightSpline.addPoint(1.0f, 110.0f);
        heightSpline.addPoint(0.8f, 100.0f);
        heightSpline.addPoint(0.70f, 80.0f);
        heightSpline.addPoint(0.5f, 71.0f);
        heightSpline.addPoint(0.3f, 67.0f);
        heightSpline.addPoint(0.1f, 66.0f);

        // -0.09 to 0.0: Beach
        heightSpline.addPoint(0.0f, 65.0f);
        heightSpline.addPoint(-0.09f, 64.0f);

        // 0.0 to -0.8: THE OPEN SEA
        heightSpline.addPoint(-0.35f, 55.0f);
        heightSpline.addPoint(-0.75f, 50.0f);

        // -0.8 to -1.0: Tropical Islands
        heightSpline.addPoint(-0.80f, 64.0f);
        heightSpline.addPoint(-0.94f, 70.0f);
        heightSpline.addPoint(-1.0f, 85.0f);

        for (float i = 1.0F; i > -1.0F; i -= 0.01F) {
            System.out.println(i + ": " + heightSpline.sample(i));
        }

        // Squash Spline
        squashSpline.addPoint(1.0f, 1.2f);   // Extreme 3D verticality for mainland
        squashSpline.addPoint(0.1f, 10.0f);  // Flatten the mainland beaches
        squashSpline.addPoint(-0.4f, 4.0f);  // Standard sea floor
        squashSpline.addPoint(-1.0f, 2.5f);  // Rugged enough for atolls

        // Erosion Spline
        erosionSpline.addPoint(-0.5f, 7.0f);
        erosionSpline.addPoint(0.0f, 3.0f);
        erosionSpline.addPoint(0.2f, 0.0f);
        erosionSpline.addPoint(0.4f, -2.0f);
        erosionSpline.addPoint(0.8f, -8.0f);
        erosionSpline.addPoint(1.0f, -12.0f);

        // Peaks & Valleys Spline
        pvSpline.addPoint(-1.0f, -10.0f);
        pvSpline.addPoint(-0.3f, -2.0f);
        pvSpline.addPoint(0.0f, 0.0f);
        pvSpline.addPoint(0.4f, 7.0f);
        pvSpline.addPoint(0.8f, 10.0f);
        pvSpline.addPoint(1.0f, 25.0f);
    }

    public double calculateDensity(int x, int y, int z, double c, double e, double riv) {
        // Base Terrain Height
        float finalHeight = heightSpline.sample((float) c);

        // Erosion
        float erosionOffset = erosionSpline.sample((float) e);

        // Rivers
        float riverIntensity = 0.0f;
        if (riv < 0.06f) {
            riverIntensity = 1.0f - ((float) riv / 0.06f);

            erosionOffset *= (1.0f - riverIntensity);

            // Target height for the river bed
            float riverFloor = 60.0f;

            // Blend finalHeight down to riverFloor based on intensity
            finalHeight += erosionOffset;
            finalHeight += (riverFloor - finalHeight) * riverIntensity;
        } else {
            finalHeight += erosionOffset;
        }

        double noise3d = 0.0D;
        if (c > 0.05D && y > 63) {
            double raw3d = terrainNoise.samplePoint(x, y, z, 0.02, 0.03, 0.02) * 1.5D;
            // Only the highest peaks of raw3d become occasional 3D boulders/overhangs
            double peak = Math.max(0.0D, raw3d - 0.14D);

            // Fade out well above finalHeight so 3D peaks don't float in mid-air
            double aboveGround = y - finalHeight;
            double groundAttachMask = 1.0D - MathHelper.clamp((aboveGround - 10.0D) / 6.0D, 0.0D, 1.0D);

            double landMask = MathHelper.clamp((c - 0.05D) / 0.25D, 0.0D, 1.0D);
            double riverMask = 1.0D - riverIntensity;

            noise3d = peak * 18.0D * landMask * riverMask * groundAttachMask;
        }

        return ((finalHeight - y) / 4.0) + noise3d;
    }

    public BlockState resolveBlock(int x, int y, int z, double c, double e, double riv, double[] density) {
        // Air & Water
        if (density[y] <= 0.0D) {
            // Anything below sea level that isn't solid ground becomes water
            return (y <= 64) ? Block.WATER.getDefaultState() : States.AIR.get();
        }

        // Terrain
        // Check if there is air or water above to determine if this is the surface
        boolean surface = (y >= 127);
        
        surface |= density[y + 1] <= 0.0D;
        
        boolean soil = surface;
        soil |= density[y + 2] <= 0.0D;
        soil |= density[y + 3] <= 0.0D;
        soil |= density[y + 4] <= 0.0D;

        if (surface || soil) {
            float erosionOffset = erosionSpline.sample((float) e);
            
            // Under the sea level
            if (y <= 63) {
                if (riv < 0.06D) {
                    // River Bed
                    return OldBiomeListener.TROPICS_RIVER.surfaceBlock.getDefaultState();
                } else {
                    // Ocean Floor
                    if (c < -0.4D) {
                        return OldBiomeListener.TROPICS_DEEP_OCEAN.surfaceBlock.getDefaultState();
                    }
                    
                    // Shallow Ocean Floor
                    return OldBiomeListener.TROPICS_OCEAN.surfaceBlock.getDefaultState();
                }
            }

            float beachLimit = 65.0f + erosionOffset;
            
            // Mainland Beach / Shallows (-0.5 to 0.0)
            if (c < 0.0D && c > -0.5D && y <= beachLimit) {
                return OldBiomeListener.TROPICS_BEACH.surfaceBlock.getDefaultState();
            }
            
            // Mainland (1.0 to 0.0)
            if (c > 0.0D) {
                OldTropiBiome tropiBiome = biomeSource.getTropiBiome(x,z,c,e,riv);
                
                if (tropiBiome == OldBiomeListener.TROPICS_RIVER && y >= 68) {
                    if (surface) {
                        return Block.GRASS_BLOCK.getDefaultState();
                    }
                    
                    return Block.DIRT.getDefaultState();
                }
                
                if (surface) {
                    return tropiBiome.surfaceBlock.getDefaultState();
                }
                
                return tropiBiome.soilBlock.getDefaultState();
            }

            // Tropical Island & its surroundings (~ -0.7 to -1.0)
            if (c < -0.7D) {
                if (c > -0.85D) {
                    return OldBiomeListener.TROPICS_ISLAND_BEACH.surfaceBlock.getDefaultState();
                }

                return OldBiomeListener.TROPICS_ISLAND.surfaceBlock.getDefaultState();
            }
        }

        // Stone Layers
        return Block.STONE.getDefaultState();
    }

    @Override
    public Chunk getChunk(int chunkX, int chunkZ) {
        long nanoTime = System.nanoTime();
        
        FlattenedChunk chunk = new FlattenedChunk(world, chunkX, chunkZ);

        // Place Bedrock Layer
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                chunk.setBlockState(x, 0, z, Block.BEDROCK.getDefaultState());
            }
        }

        // Place Other Layers
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int worldX = (chunkX * 16) + x;
                int worldZ = (chunkZ * 16) + z;

                double c = continentalNoise.samplePoint(worldX, worldZ, 0.0025, 0.0025) * 1.9D;
                double e = erosionNoise.samplePoint(worldX, worldZ, 0.0075, 0.0075);
                double riv = Math.abs(riverNoise.samplePoint(worldX, worldZ, 0.0035, 0.0035));

                float erosionOffset = erosionSpline.sample((float) e);
                double seaThreshold = -0.09D - (Math.max(0, erosionOffset) * 0.02D);
                
                // Widen rivers approaching sea
                if (c > seaThreshold && c < 0.0D) {
                    riv -= MathHelper.clamp((Math.abs(c) * 0.25D), 0.00D, 0.04D);
                }

                // Reduce the effect of rivers as they blend into sea
                if (c <= seaThreshold) {
                    double erosionMuffler = MathHelper.clamp(1.0D - (erosionOffset / 10.0D), 0.0D, 1.0D);
                    riv += (Math.abs(c) + seaThreshold) * erosionMuffler;
                }

                double[] densities = new double[132];
                for (int y = 0; y < densities.length; y++) {
                    if (y <= 127) {
                        densities[y] = calculateDensity(worldX, y, worldZ, c, e, riv);
                    } else {
                        densities[y] = 0.0D;
                    }
                }
                
                for (int y = 0; y < 127; y++) {
                    BlockState state = resolveBlock(worldX, y, worldZ, c, e, riv, densities);
                    setChunkState(chunk, x, y, z, state);
                }
            }
        }

        chunk.populateHeightMap();
        chunk.populateBlockLight();

        System.err.println("Chunk took " + ((System.nanoTime() - nanoTime) / 1000) + "μs to generate.");
        return chunk;
    }

    @Override
    public void decorate(ChunkSource source, int x, int z) {

    }

    @Override
    public boolean isChunkLoaded(int x, int z) {
        return true;
    }

    @Override
    public Chunk loadChunk(int chunkX, int chunkZ) {
        return this.getChunk(chunkX, chunkZ);
    }

    private void setChunkState(FlattenedChunk chunk, int x, int y, int z, BlockState state) {
        ChunkSection section = chunk.getOrCreateSection(y, true);
        if (section == null) {
            return;
        }

        section.setBlockState(x, y & 15, z, state);
        chunk.dirty = true;
    }

    @Override
    public boolean save(boolean flag, LoadingDisplay loadingDisplay) {
        return false;
    }

    @Override
    public boolean tick() {
        return false;
    }

    @Override
    public boolean canSave() {
        return false;
    }

    @Override
    public String getDebugInfo() {
        return "TropicsChunkSource";
    }
}
