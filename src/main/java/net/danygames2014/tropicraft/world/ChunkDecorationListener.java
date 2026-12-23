package net.danygames2014.tropicraft.world;

import net.danygames2014.tropicraft.block.FruitTreeVariant;
import net.danygames2014.tropicraft.world.feature.*;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.modificationstation.stationapi.api.event.world.WorldEvent;
import net.modificationstation.stationapi.api.event.world.gen.WorldGenEvent;

import static net.danygames2014.tropicraft.Tropicraft.WORLDGEN_CONFIG;

@SuppressWarnings({"RedundantLabeledSwitchRuleCodeBlock", "unused"})
public class ChunkDecorationListener {
    public static BambooPatchFeature bambooPatchFeature;
    public static SmallPalmTreeFeature smallPalmTreeFeature;
    public static CurvedPalmTreeFeature curvedPalmTreeFeature;
    public static TallPalmTreeFeature tallPalmTreeFeature;
    public static FlowerPatchFeature flowerPatchFeature;
    public static PineapplePatchFeature pineapplePatchFeature;
    public static IslandHeadFeature islandHeadFeature;
    public static FruitTreeFeature grapefruitTreeFeature;
    public static FruitTreeFeature lemonTreeFeature;
    public static FruitTreeFeature limeTreeFeature;
    public static FruitTreeFeature orangeTreeFeature;

    private boolean featuresInitialized = false;
    
    @EventListener
    public void decorate(WorldGenEvent.ChunkDecoration event) {
        if (event.world.dimension.id == 0) {
            decorateOverworld(event);
        }
    }

    public void decorateOverworld(WorldGenEvent.ChunkDecoration event) {
        if (!featuresInitialized) {
            initFeatures(event.world);
        }
        
        /// Features that can generate in Cold Biomes
        // Island Heads
        if (WORLDGEN_CONFIG.islandHead.generateIslandHeads && event.random.nextInt(WORLDGEN_CONFIG.islandHead.islandHeadGenChance) == 0) {
            islandHeadFeature.generate(event.world, event.random, event.x, 0, event.z);
        }

        /// Features that cannot generate in Cold Biomes
        // Temporary replacement for this check:
        // if ((event.world.method_1781().method_1786(event.x, event.z) > 0.5D)) { // Temperature is above 0.5
        if (event.biome == Biome.TUNDRA || event.biome == Biome.TAIGA) {
            return;
        }

        // Palms
        if (WORLDGEN_CONFIG.palm.generatePalms && event.random.nextInt(WORLDGEN_CONFIG.palm.palmGenChance) == 0) {
            switch (event.random.nextInt(6)) {
                case 0, 1, 2 -> {
                    smallPalmTreeFeature.generate(event.world, event.random, event.x, 0, event.z);
                }
                case 3, 4 -> {
                    curvedPalmTreeFeature.generate(event.world, event.random, event.x, 0, event.z);
                }
                case 5 -> {
                    tallPalmTreeFeature.generate(event.world, event.random, event.x, 0, event.z);
                }
            }
        }

        // Flowers
        if (WORLDGEN_CONFIG.flower.generateFlowers && event.random.nextInt(WORLDGEN_CONFIG.flower.flowerGenChance) == 0) {
            flowerPatchFeature.generate(event.world, event.random, event.x, 0, event.z);
        }

        // Pineapple
        if (WORLDGEN_CONFIG.pineapple.generatePineapples && event.random.nextInt(WORLDGEN_CONFIG.pineapple.pineappleGenChance) == 0) {
            pineapplePatchFeature.generate(event.world, event.random, event.x, 0, event.z);
        }

        // Bamboo Patch
        if (WORLDGEN_CONFIG.bamboo.generateBamboo && (event.random.nextInt(WORLDGEN_CONFIG.bamboo.bambooGenChance) == 0)) {
            bambooPatchFeature.generate(event.world, event.random, event.x + 8, 0, event.z + 8);
        }
    }

    @EventListener
    public void worldInit(WorldEvent.Init event) {
        initFeatures(event.world);
    }
    
    public void initFeatures(World world) {
        bambooPatchFeature = new BambooPatchFeature();
        smallPalmTreeFeature = new SmallPalmTreeFeature(world);
        flowerPatchFeature = new FlowerPatchFeature();
        pineapplePatchFeature = new PineapplePatchFeature();
        islandHeadFeature = new IslandHeadFeature(world);
        curvedPalmTreeFeature = new CurvedPalmTreeFeature(world);
        tallPalmTreeFeature = new TallPalmTreeFeature(world);
        grapefruitTreeFeature = new FruitTreeFeature(FruitTreeVariant.GRAPEFRUIT);
        lemonTreeFeature = new FruitTreeFeature(FruitTreeVariant.LEMON);
        limeTreeFeature = new FruitTreeFeature(FruitTreeVariant.LIME);
        orangeTreeFeature = new FruitTreeFeature(FruitTreeVariant.ORANGE);
        featuresInitialized = true;
    }
}
