package net.danygames2014.tropicraft.world.biome;

import net.danygames2014.tropicraft.entity.FrogEntity;
import net.danygames2014.tropicraft.entity.PoisonousFrogEntity;
import net.danygames2014.tropicraft.entity.TropiCreeperEntity;
import net.danygames2014.tropicraft.entity.TropiSkeletonEntity;
import net.minecraft.block.Block;
import net.minecraft.entity.mob.SpiderEntity;

public class TropicsTrainforestBiome extends TropicraftBiome {
    public TropicsTrainforestBiome(int id) {
        super(id);
        this.surfaceBlock = Block.GRASS_BLOCK;
        this.soilBlock = Block.DIRT;
        this.beachAlternateTopBlock = Block.GRAVEL;
        this.beachAlternateFillerBlock = Block.GRAVEL;
        this.beachAlternateLayerLowered = true;

        this.addMobWithNaturalSpawn(FrogEntity.class, 1, 3, 14);
        this.addMobWithNaturalSpawn(PoisonousFrogEntity.RedPoisonousFrogEntity.class, 1, 3, 12);
        this.addMobWithNaturalSpawn(PoisonousFrogEntity.YellowPoisonousFrogEntity.class, 1, 3, 12);
        this.addMobWithNaturalSpawn(PoisonousFrogEntity.BluePoisonousFrogEntity.class, 1, 3, 12);
//        this.addMobWithNaturalSpawn(EntityAshenHunter.class, 1, 3, 4);
        
        this.addMonsterWithNaturalSpawn(SpiderEntity.class, 2, 2, 10);
        this.addMonsterWithNaturalSpawn(TropiSkeletonEntity.class, 2, 4, 10);
        this.addMobWithNaturalSpawn(TropiCreeperEntity.class, 1, 2, 5);
    }
}
