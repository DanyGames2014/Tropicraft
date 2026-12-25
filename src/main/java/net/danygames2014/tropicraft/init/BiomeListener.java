package net.danygames2014.tropicraft.init;

import net.danygames2014.tropicraft.world.biome.TropicraftBiome;
import net.danygames2014.tropicraft.world.biome.TropicsBiome;
import net.danygames2014.tropicraft.world.biome.TropicsOceanBiome;
import net.danygames2014.tropicraft.world.biome.TropicsTrainforestBiome;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.event.world.biome.BiomeRegisterEvent;

public class BiomeListener {
    public static final TropicraftBiome[] BY_ID = new TropicraftBiome[256];
    
    public static TropicraftBiome tropicsOcean;
    public static TropicraftBiome tropics;
    public static TropicraftBiome rainforestPlains;
    public static TropicraftBiome rainforestHills;
    public static TropicraftBiome rainforestMountains;
    public static TropicraftBiome tropicsRiver;
    public static TropicraftBiome beach;
    public static TropicraftBiome lake;

    @EventListener
    public void registerBiomes(BiomeRegisterEvent event) {
        tropicsOcean = new TropicsOceanBiome(60)
                .setBiomeName("Tropics Ocean")
                .setColor(0xFF47CD33) // 1.2.5: 9285632 1.12.2: 0xFF47CD33
                .setHeight(-1.0F, 0.1F)
                .setTemperatureAndDownfall(0.8F, 0.5F);
        tropics = new TropicsBiome(61)
                .setBiomeName("Tropics")
                .setColor(0xFF47CD33) // 1.2.5: 9286496 1.12.2: 0xFF47CD33
                .setHeight(0.05F, 0.3F)
                .setTemperatureAndDownfall(0.8F, 0.5F);
        rainforestPlains = new TropicsTrainforestBiome(62)
                .setBiomeName("Rainforest Plains")
                .setColor(0xFF2F961E) // 1.2.5: 1148975 1.12.2: 0xFF47CD33
                .setHeight(0.4F, 0.5F)
                .setTemperatureAndDownfall(0.6F, 0.8F);
        rainforestHills = new TropicsTrainforestBiome(63)
                .setBiomeName("Rainforest Hills")
                .setColor(0xFF2F961E) // 1.2.5: 1148975 1.12.2: 0xFF47CD33
                .setHeight(0.4F, 0.9F)
                .setTemperatureAndDownfall(0.6F, 0.8F);
        rainforestMountains = new TropicsTrainforestBiome(64)
                .setBiomeName("Rainforest Mountains")
                .setColor(0xFF2F961E) // 1.2.5: 1148975 1.12.2: 0xFF47CD33
                .setHeight(0.5F, 1.3F)
                .setTemperatureAndDownfall(0.6F, 0.8F);
        tropicsRiver = new TropicsOceanBiome(65)
                .setBiomeName("Tropics River")
                .setColor(0xFF47CD33) // 1.2.5: 9285632 1.12.2: 0xFF47CD33
                .setHeight(-0.7F, 0.0F)
                .setTemperatureAndDownfall(0.8F, 0.5F);
        beach = new TropicraftBiome(66)
                .setBiomeName("Beach")
                .setColor(0xFF47CD33) // 1.2.5: 9285632 1.12.2: 0xFF47CD33
                .setHeight(0.1F, -0.1F)
                .setTemperatureAndDownfall(0.7F, 0.6F);
        lake = new TropicsOceanBiome(67)
                .setBiomeName("Lake")
                .setColor(0xFF47CD33) // 1.2.5: 9285632 1.12.2: 0xFF47CD33
                .setHeight(-0.6F, 0.1F)
                .setTemperatureAndDownfall(0.8F, 0.5F);
    }
}
