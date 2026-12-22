package net.danygames2014.tropicraft.init;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.world.old.biome.OldTropiBiome;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.modificationstation.stationapi.api.event.world.biome.BiomeRegisterEvent;
import net.modificationstation.stationapi.api.worldgen.biome.BiomeBuilder;

public class OldBiomeListener {
    public static OldTropiBiome TROPICS_OCEAN;
    public static OldTropiBiome TROPICS_DEEP_OCEAN;
    public static OldTropiBiome TROPICS_ISLAND_BEACH;
    public static OldTropiBiome TROPICS_ISLAND;

    public static OldTropiBiome TROPICS_BEACH;
    public static OldTropiBiome TROPICS;
    public static OldTropiBiome TROPICS_DUNES;
    public static OldTropiBiome TROPICS_RAINFOREST;
    public static OldTropiBiome TROPICS_ORCHARD;
    public static OldTropiBiome TROPICS_RIVER;
    public static OldTropiBiome TROPICS_PLAINS;
    public static OldTropiBiome TROPICS_PEAKS;

    @EventListener
    public void registerBiomes(BiomeRegisterEvent event) {
        // Water Biomes
        TROPICS_OCEAN = new OldTropiBiome(BiomeBuilder.start("tropics_ocean")
                .grassAndLeavesColor(0x08BA10)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.DIAMOND_BLOCK).setSoilBlock(Block.SAND);

        TROPICS_DEEP_OCEAN = new OldTropiBiome(BiomeBuilder.start("tropics_deep_ocean")
                .grassAndLeavesColor(0x08BA10)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.LAPIS_BLOCK).setSoilBlock(Block.SAND);

        // Island
        TROPICS_ISLAND_BEACH = new OldTropiBiome(BiomeBuilder.start("tropics_island_beach")
                .grassAndLeavesColor(0x08CA15)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Tropicraft.purifiedSand).setSoilBlock(Block.SAND);

        TROPICS_ISLAND = new OldTropiBiome(BiomeBuilder.start("tropics_island")
                .grassAndLeavesColor(0x08CA15)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.GRASS_BLOCK).setSoilBlock(Block.DIRT);

        // Land Biomes
        TROPICS_BEACH = new OldTropiBiome(BiomeBuilder.start("tropics_beach")
                .grassAndLeavesColor(0x08FA36)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.SAND).setSoilBlock(Block.SAND);

        TROPICS = new OldTropiBiome(BiomeBuilder.start("tropics")
                .grassAndLeavesColor(0x08FA36)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.GRASS_BLOCK).setSoilBlock(Block.DIRT);

        TROPICS_DUNES = new OldTropiBiome(BiomeBuilder.start("tropics_dunes")
                .grassAndLeavesColor(0x08FA36)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.CLAY).setSoilBlock(Block.SAND);

        TROPICS_RAINFOREST = new OldTropiBiome(BiomeBuilder.start("tropics_rainforest")
                .grassAndLeavesColor(0x08FA36)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.OBSIDIAN).setSoilBlock(Block.DIRT);

        TROPICS_ORCHARD = new OldTropiBiome(BiomeBuilder.start("tropics_orchard")
                .grassAndLeavesColor(0x08FA36)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.MOSSY_COBBLESTONE).setSoilBlock(Block.DIRT);

        TROPICS_RIVER = new OldTropiBiome(BiomeBuilder.start("tropics_river")
                .grassAndLeavesColor(0x08FA36)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.BRICKS).setSoilBlock(Block.SAND);

        TROPICS_PLAINS = new OldTropiBiome(BiomeBuilder.start("tropics_plains")
                .grassAndLeavesColor(0x08FA36)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.IRON_BLOCK).setSoilBlock(Block.DIRT);

        TROPICS_PEAKS = new OldTropiBiome(BiomeBuilder.start("tropics_peaks")
                .grassAndLeavesColor(0x08FA36)
                .precipitation(true)
                .snow(false)
                .noDimensionFeatures()
                .build()
        ).setSurfaceBlock(Block.STONE).setSoilBlock(Block.STONE);
    }
}
