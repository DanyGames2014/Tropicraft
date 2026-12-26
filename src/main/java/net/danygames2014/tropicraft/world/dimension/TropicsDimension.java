package net.danygames2014.tropicraft.world.dimension;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.world.biome.source.TropicsBiomeSource;
import net.danygames2014.tropicraft.world.chunk.TropicsChunkGenerator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.EnvironmentInterface;
import net.minecraft.world.chunk.ChunkSource;
import net.minecraft.world.dimension.Dimension;
import net.modificationstation.stationapi.api.client.world.dimension.TravelMessageProvider;

@EnvironmentInterface(value = EnvType.CLIENT, itf = TravelMessageProvider.class)
public class TropicsDimension extends Dimension implements TravelMessageProvider {

    public TropicsDimension(int id) {
        this.id = id;
    }

    @Override
    public boolean isValidSpawnPoint(int x, int z) {
        return this.world.getSpawnBlockId(x, z) == Tropicraft.purifiedSand.id;
    }

    // Translation
    @Override
    public String getEnteringTranslationKey() {
        return "dim.tropicraft.tropics.entering";
    }

    @Override
    public String getLeavingTranslationKey() {
        return "dim.tropicraft.tropics.leaving";
    }

    // Worldgen
    @Override
    protected void initBiomeSource() {
        biomeSource = new TropicsBiomeSource(world);
    }

    @Override
    public ChunkSource createChunkGenerator() {
        return new TropicsChunkGenerator(world, world.getSeed());
    }

    @Override
    public int getHeight() {
        return 256;
    }
}
