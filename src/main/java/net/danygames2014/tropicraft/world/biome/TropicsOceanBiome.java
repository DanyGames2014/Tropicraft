package net.danygames2014.tropicraft.world.biome;

import net.minecraft.entity.passive.SquidEntity;

public class TropicsOceanBiome extends TropicraftBiome {
    public TropicsOceanBiome(int id) {
        super(id);
        
        this.addWaterMobWithNaturalSpawn(SquidEntity.class, 1, 2, 5);
//        this.addWaterMobWithNaturalSpawn(EntityStarfish.class, 1, 4, 18);
//        this.addWaterMobWithNaturalSpawn(EntityMarlin.class, 1, 3, 20);
//        this.addWaterMobWithNaturalSpawn(EntityTropicalFish.class, 1, 1, 29);
//        this.addWaterMobWithNaturalSpawn(EntitySeaTurtle.class, 3, 7, 15);
//        this.addWaterMobWithNaturalSpawn(EntityManOWar.class, 1, 1, 14);
    }
}
