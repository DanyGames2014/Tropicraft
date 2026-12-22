package net.danygames2014.tropicraft.world.old.olddimension;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.EnvironmentInterface;
import net.minecraft.world.chunk.ChunkSource;
import net.minecraft.world.dimension.Dimension;
import net.modificationstation.stationapi.api.client.world.dimension.TravelMessageProvider;

import java.util.Random;

@EnvironmentInterface(value = EnvType.CLIENT, itf = TravelMessageProvider.class)
public class OldTropicsDimension extends Dimension implements TravelMessageProvider {
    public Random random;
    public OldChunkProviderTropics chunkProvider;
    
    public OldTropiNoiseSampler2D continentalNoise;
    public OldTropiNoiseSampler2D erosionNoise;
    public OldTropiNoiseSampler2D peakValleyNoise;
    public OldTropiNoiseSampler2D riverNoise;
    public OldTropiNoiseSampler2D biomeNoise;
    
    public OldTropiNoiseSampler3D terrainNoise;
    
    public OldTropicsDimension(int id) {
        this.id = id;
    }

    @Override
    protected void initBiomeSource() {
        random = new Random(this.world.getSeed());
        int seed = random.nextInt();
        
        continentalNoise = new OldTropiNoiseSampler2D(seed, 5, 0.5, 2.0);
        erosionNoise = new OldTropiNoiseSampler2D(seed + 1, 6, 0.45, 2.0);
        peakValleyNoise = new OldTropiNoiseSampler2D(seed + 2, 7, 0.45, 2.0);
        riverNoise = new OldTropiNoiseSampler2D(seed + 3, 5, 0.45, 2.0);
        terrainNoise = new OldTropiNoiseSampler3D(seed + 4, 3, 0.5, 2.0);
        
        biomeNoise = new OldTropiNoiseSampler2D(seed + 5, 3, 0.5, 2.0);
        
        biomeSource = new OldTropicsBiomeSource(this.world, this);
    }
    
    @Override
    public String getEnteringTranslationKey() {
        return "dim.tropicraft.tropics.entering";
    }

    @Override
    public String getLeavingTranslationKey() {
        return "dim.tropicraft.tropics.leaving";
    }

    @Override
    public ChunkSource createChunkGenerator() {
        this.chunkProvider = new OldChunkProviderTropics(this.world, this.world.getSeed(), this);
        return this.chunkProvider;
    }
}
