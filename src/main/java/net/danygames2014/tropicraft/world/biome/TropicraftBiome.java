package net.danygames2014.tropicraft.world.biome;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.init.BiomeListener;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.world.biome.Biome;

public class TropicraftBiome extends Biome {
    public int id;
    public float baseHeight;
    public float heightVariation;
    public float temperature;
    public float downfall;
    
    public Block surfaceBlock = Block.GRASS_BLOCK;
    public Block soilBlock = Block.DIRT;
    public Block beachTopBlock = Tropicraft.purifiedSand;
    public Block beachFillerBlock = Block.SANDSTONE;
    public boolean beachLayerLowered = false;
    public Block beachAlternateTopBlock = Block.SAND;
    public Block beachAlternateFillerBlock = Block.SANDSTONE;
    public boolean beachAlternateLayerLowered = false;
    public Block underwaterTopBlock = Block.DIRT;
    public Block underwaterFillerBlock = Block.DIRT;
    
    public TropicraftBiome(int id) {
        this.id = id;
        BiomeListener.BY_ID[id] = this;
    }

    public TropicraftBiome setBiomeName(String name) {
        this.setName(name);
        return this;
    }

    public TropicraftBiome setSurfaceBlock(Block surfaceBlock) {
        this.surfaceBlock = surfaceBlock;
        return this;
    }

    public TropicraftBiome setSoilBlock(Block soilBlock) {
        this.soilBlock = soilBlock;
        return this;
    }
    
    public TropicraftBiome setColor(int color) {
        this.grassColor = color;
        
        // Vanilla
        this.setGrassColor(color);
        this.setFoliageColor(color);
        
        // StationAPI
        this.setLeavesColor(color);
        this.setFixedGrassColorProvider(color);
        return this;
    }
    
    public TropicraftBiome setTemperatureAndDownfall(float temperature, float downfall) {
        if (temperature > 0.1F && temperature < 0.2F) {
            throw new IllegalArgumentException("Please avoid temperatures in the range 0.1 - 0.2 because of snow");
        }

        this.temperature = temperature;
        this.downfall = downfall;
        return this;
    }

    public TropicraftBiome setHeight(float baseHeight, float heightVariation) {
        this.baseHeight = baseHeight;
        this.heightVariation = heightVariation;
        return this;
    }

    protected void addMobWithNaturalSpawn(Class<? extends Entity> clazz, int minGroupSize, int maxGroupSize, int weight) {
        this.addPassiveEntity(clazz, weight);
    }

    protected void addMonsterWithNaturalSpawn(Class<? extends Entity> clazz, int minGroupSize, int maxGroupSize, int weight) {
        this.addHostileEntity(clazz, weight);
    }

    protected void addWaterMobWithNaturalSpawn(Class<? extends Entity> clazz, int minGroupSize, int maxGroupSize, int weight) {
        this.addWaterEntity(clazz, weight);
    }

    public final int getScaledDownfall() {
        return (int)(this.downfall * 65536.0F);
    }

    public final int getScaledTemperature() {
        return (int)(this.temperature * 65536.0F);
    }
}
