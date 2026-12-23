package net.danygames2014.tropicraft.world;

import net.danygames2014.tropicraft.block.FruitTreeVariant;
import net.danygames2014.tropicraft.world.dimension.TropicsDimension;
import net.danygames2014.tropicraft.world.feature.*;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.feature.ClayOreFeature;
import net.minecraft.world.gen.feature.GrassPatchFeature;
import net.minecraft.world.gen.feature.SugarCanePatchFeature;
import net.modificationstation.stationapi.api.event.world.WorldEvent;
import net.modificationstation.stationapi.api.event.world.gen.WorldGenEvent;

import java.util.Random;

import static net.danygames2014.tropicraft.Tropicraft.WORLDGEN_CONFIG;
import static net.danygames2014.tropicraft.Tropicraft.canna;

@SuppressWarnings({"RedundantLabeledSwitchRuleCodeBlock", "unused"})
public class ChunkDecorationListener {
    public static BambooPatchFeature bambooPatchFeature;
    public static SmallPalmTreeFeature smallPalmTreeFeature;
    public static CurvedPalmTreeFeature curvedPalmTreeFeature;
    public static TallPalmTreeFeature tallPalmTreeFeature;
    public static FlowerPatchFeature flowerPatchFeature;
    public static PineapplePatchFeature pineapplePatchFeature;
    public static IslandHeadFeature islandHeadFeature;
    
    // Tropics specific
    public static FruitTreeFeature grapefruitTreeFeature;
    public static FruitTreeFeature lemonTreeFeature;
    public static FruitTreeFeature limeTreeFeature;
    public static FruitTreeFeature orangeTreeFeature;
    public static GrassPatchFeature grassPatchFeature;
    public static SugarCanePatchFeature sugarCanePatchFeature;

    private boolean featuresInitialized = false;
    
    @EventListener
    public void decorate(WorldGenEvent.ChunkDecoration event) {
        if (event.world.dimension.id == 0) {
            decorateOverworld(event);
        }
        
        if (event.world.dimension instanceof TropicsDimension) {
            decorateTropics(event);
        }
    }

    public void decorateOverworld(WorldGenEvent.ChunkDecoration event) {
        if (!featuresInitialized) {
            initFeatures();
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

    private void decorateTropics(WorldGenEvent.ChunkDecoration event) {
        if (!featuresInitialized) {
            initFeatures();
        }

        World world = event.world;
        Random random = event.random;
        
//        boolean flag = this.villageGenerator.a(this.worldObj, this.rand, i, j);
//        this.cavegen.generateWater(this.worldObj, i, j);
//        if (mod_tropicraft.generateVolcanoes) {
//            Vec3i volcanoCoords = this.volcanoGen.getVolcanoNear(this.worldObj, i, j);
//            if (volcanoCoords != null) {
//                this.worldObj.setBlockQuietly(volcanoCoords.x, 1, volcanoCoords.z, mod_tropicraft.volcanoHelper.id);
//            }
//        }
//        this.generateOres(cx, cz);

        // Grass Patch
        grassPatchFeature.generate(world, random, event.x + 6 + random.nextInt(4), 64 + random.nextInt(15), event.z + 6 + random.nextInt(4));

//        if (this.isRainforestBiome(biome)) {
//            if (this.rand.nextInt(350) == 0) {
//                int x = this.rand.nextInt(16) + cx + 8;
//                int z = this.rand.nextInt(16) + cz + 8;
//                new WorldGenHomeTree(this.worldObj, this.rand).generate(x, 0, z);
//            }
//
//            if (this.rand.nextInt(2) == 0) {
//                for (int r = 0; r < 6; r++) {
//                    int x = this.rand.nextInt(16) + cx + 8;
//                    int z = this.rand.nextInt(16) + cz + 8;
//                    new WorldGenTallRTree(this.worldObj, this.rand, true).generate(x, this.getTerrainHeightAt(x, z), z);
//                }
//            }
//
//            for (int r = 0; r < 4; r++) {
//                int x = this.rand.nextInt(16) + cx + 8;
//                int z = this.rand.nextInt(16) + cz + 8;
//                new WorldGenMedRTree(this.worldObj, this.rand, true).generate(x, this.getTerrainHeightAt(x, z), z);
//            }
//
//            if (this.rand.nextBoolean()) {
//                int x = this.rand.nextInt(16) + cx + 8;
//                int z = this.rand.nextInt(16) + cz + 8;
//                new WorldGenBentRainforestTree(this.worldObj, this.rand).generate(x, this.getTerrainHeightAt(x, z), z);
//            }
//
//            for (int a = 0; a < 4; a++) {
//                int x = this.rand.nextInt(16) + cx + 8;
//                int z = this.rand.nextInt(16) + cz + 8;
//                new WorldGenTualangMedium(this.worldObj, this.rand).generate(x, this.getTerrainHeightAt(x, z), z);
//            }
//
//            for (int a = 0; a < 4; a++) {
//                int x = this.rand.nextInt(16) + cx + 8;
//                int z = this.rand.nextInt(16) + cz + 8;
//                new WorldGenTualang(this.worldObj, this.rand).generate(x, this.getTerrainHeightAt(x, z), z);
//            }
//
//            for (int aaa = 0; aaa < 25; aaa++) {
//                int x = this.rand.nextInt(16) + cx + 8;
//                int z = this.rand.nextInt(16) + cz + 8;
//                new WorldGenTCUndergrowth(3, 0).a(this.worldObj, this.rand, x, this.getTerrainHeightAt(x, z), z);
//            }
//        }

        // Fruit Tree
        if (random.nextBoolean()) {
            int treeVariant = random.nextInt(0, 4);

            for (int a = 0; a < 2; a++) {
                int x = random.nextInt(16) + event.x + 8;
                int z = random.nextInt(16) + event.z + 8;
                switch (treeVariant) {
                    case 1 -> {
                        grapefruitTreeFeature.generate(world, random, x, world.getTopY(x, z), z);
                    }
                    
                    case 2 -> {
                        lemonTreeFeature.generate(world, random, x, world.getTopY(x, z), z);
                    }
                    
                    case 3 -> {
                        limeTreeFeature.generate(world, random, x, world.getTopY(x, z), z);
                    }

                    case 4 -> {
                        orangeTreeFeature.generate(world, random, x, world.getTopY(x, z), z);
                    }
                }
            }
        }

        // Sugar Cane
        for (int attempt = 0; attempt < 10; attempt++) {
            int x = event.x + random.nextInt(16) + 8;
            int y = random.nextInt(128);
            int z = event.z + random.nextInt(16) + 8;
            sugarCanePatchFeature.generate(world, random, x, y, z);
        }

//        if ((biome == BiomeGenTropicraft.tropics || biome == BiomeGenTropicraft.rainforestPlains) && this.rand.nextInt(320) == 0) {
//            int x = this.rand.nextInt(16) + cx + 8;
//            int z = this.rand.nextInt(16) + cz + 8;
//            new WorldGenTropicsTreasure().a(this.worldObj, this.rand, x, this.getTerrainHeightAt(x, z), z);
//        }

        // Island Heads
        if (event.random.nextInt(WORLDGEN_CONFIG.islandHead.islandHeadGenChance) == 0) {
            islandHeadFeature.generate(event.world, event.random, event.x, 0, event.z);
        }

//        if (this.rand.nextInt(3) == 0 && (biome == BiomeGenTropicraft.tropicsOcean || biome == BiomeGenTropicraft.b)) {
//            new WorldGenTropicraftCoral().a(this.worldObj, this.rand, cx + 6 + this.rand.nextInt(4), 64, cz + 6 + this.rand.nextInt(4));
//        }

        // Flowers
        if (event.random.nextInt(WORLDGEN_CONFIG.flower.flowerGenChance) == 0) {
            flowerPatchFeature.generate(world, random, event.x, 0, event.z);
        }

        // Pineapple
        if (event.random.nextInt(WORLDGEN_CONFIG.pineapple.pineappleGenChance) == 0) {
            pineapplePatchFeature.generate(world, random, event.x, 0, event.z);
        }
        
        // Bamboo Patch
        if ((event.random.nextInt(WORLDGEN_CONFIG.bamboo.bambooGenChance) == 0)) {
            bambooPatchFeature.generate(world, random, event.x + 8, 0, event.z + 8);
        }

        // Clay Patch
        if (random.nextBoolean()) {
            int x = random.nextInt(16) + event.x + 8;
            int z = random.nextInt(16) + event.z + 8;
            new ClayOreFeature(random.nextInt(9) + 12).generate(world, random, x, random.nextInt(16) + 56, z);
        }
        
        // Palms
        if (event.random.nextInt(WORLDGEN_CONFIG.palm.palmGenChance) == 0) {
            switch (event.random.nextInt(6)) {
                case 0, 1, 2 -> {
                    smallPalmTreeFeature.generate(world, random, event.x, 0, event.z);
                }
                case 3, 4 -> {
                    curvedPalmTreeFeature.generate(world, random, event.x, 0, event.z);
                }
                case 5 -> {
                    tallPalmTreeFeature.generate(world, random, event.x, 0, event.z);
                }
            }
        }
    }

    @EventListener
    public void worldInit(WorldEvent.Init event) {
        initFeatures();
    }
    
    public void initFeatures() {
        bambooPatchFeature = new BambooPatchFeature();
        smallPalmTreeFeature = new SmallPalmTreeFeature();
        flowerPatchFeature = new FlowerPatchFeature();
        pineapplePatchFeature = new PineapplePatchFeature();
        islandHeadFeature = new IslandHeadFeature();
        curvedPalmTreeFeature = new CurvedPalmTreeFeature();
        tallPalmTreeFeature = new TallPalmTreeFeature();
        
        // Tropics specific
        grapefruitTreeFeature = new FruitTreeFeature(FruitTreeVariant.GRAPEFRUIT);
        lemonTreeFeature = new FruitTreeFeature(FruitTreeVariant.LEMON);
        limeTreeFeature = new FruitTreeFeature(FruitTreeVariant.LIME);
        orangeTreeFeature = new FruitTreeFeature(FruitTreeVariant.ORANGE);
        grassPatchFeature = new GrassPatchFeature(Block.GRASS.id, 1);
        sugarCanePatchFeature = new SugarCanePatchFeature();
        
        featuresInitialized = true;
    }
}
