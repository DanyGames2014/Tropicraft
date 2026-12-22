package net.danygames2014.tropicraft.world.biome;

import net.danygames2014.tropicraft.entity.EIHEntity;
import net.danygames2014.tropicraft.entity.IguanaEntity;
import net.danygames2014.tropicraft.entity.TropiCreeperEntity;
import net.danygames2014.tropicraft.entity.TropiSkeletonEntity;
import net.minecraft.block.Block;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.world.gen.feature.Feature;

import java.util.Random;

public class TropicsBiome extends TropicraftBiome {
    public TropicsBiome(int id) {
        super(id);
        
        this.surfaceBlock = Block.GRASS_BLOCK;
        this.soilBlock = Block.DIRT;
        
        this.addMobWithNaturalSpawn(IguanaEntity.class, 4, 4, 20);
        this.addMobWithNaturalSpawn(EIHEntity.class, 1, 1, 10);
        //this.addMobWithNaturalSpawn(EntityVMonkey.class, 4, 4, 20);
        this.addMobWithNaturalSpawn(CowEntity.class, 4, 4, 10);
        this.addMobWithNaturalSpawn(SheepEntity.class, 4, 4, 10);
        this.addMobWithNaturalSpawn(ChickenEntity.class, 2, 4, 5);

        //this.addWaterMobWithNaturalSpawn(EntityTropicalFish.class, 1, 1, 8);
        
        this.addMobWithNaturalSpawn(TropiCreeperEntity.class, 1, 2, 5);
        this.addMonsterWithNaturalSpawn(SpiderEntity.class, 2, 2, 10);
        this.addMonsterWithNaturalSpawn(TropiSkeletonEntity.class, 2, 4, 10);
    }

    @Override
    public Feature getRandomTreeFeature(Random random) {
        // System.out.println("getting called");
        // return new WorldGenTropicraftFruitTrees(false, new Random().nextInt(4));
        
        return super.getRandomTreeFeature(random);
    }
}
