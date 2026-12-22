package net.danygames2014.tropicraft.world.old.biome;

import net.minecraft.block.Block;
import net.minecraft.world.biome.Biome;

public class OldTropiBiome {
    public Biome biome;
    public Block surfaceBlock;
    public Block soilBlock;
    
    public OldTropiBiome(Biome biome) {
        this.biome = biome;
    }
    
    public OldTropiBiome setSurfaceBlock(Block surfaceBlock) {
        this.surfaceBlock = surfaceBlock;
        return this;
    }
    
    public OldTropiBiome setSoilBlock(Block soilBlock) {
        this.soilBlock = soilBlock;
        return this;
    }
}
