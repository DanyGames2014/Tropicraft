package net.danygames2014.tropicraft;

import net.danygames2014.tropicraft.achievement.TropicraftAchievements;
import net.danygames2014.tropicraft.block.*;
import net.danygames2014.tropicraft.block.bamboochest.BambooChestBlock;
import net.danygames2014.tropicraft.block.sifter.SifterBlock;
import net.danygames2014.tropicraft.block.sifter.SifterBlockEntity;
import net.danygames2014.tropicraft.block.sifter.SifterBlockEntityRenderer;
import net.danygames2014.tropicraft.block.template.*;
import net.danygames2014.tropicraft.block.volcano.TemporaryLavaBlock;
import net.danygames2014.tropicraft.block.volcano.VolcanoBlock;
import net.danygames2014.tropicraft.block.volcano.VolcanoBlockEntity;
import net.danygames2014.tropicraft.entity.*;
import net.danygames2014.tropicraft.entity.renderer.*;
import net.danygames2014.tropicraft.event.MaskRegisterEvent;
import net.danygames2014.tropicraft.event.SiftingRecipeRegisterEvent;
import net.danygames2014.tropicraft.init.MaskListener;
import net.danygames2014.tropicraft.item.*;
import net.danygames2014.tropicraft.item.armor.ScaleArmorItem;
import net.danygames2014.tropicraft.item.food.PinaColadaItem;
import net.danygames2014.tropicraft.item.mask.MaskItem;
import net.danygames2014.tropicraft.world.dimension.TropicsDimension;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.glasslauncher.mods.gcapi3.api.ConfigRoot;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.modificationstation.stationapi.api.StationAPI;
import net.modificationstation.stationapi.api.client.event.block.entity.BlockEntityRendererRegisterEvent;
import net.modificationstation.stationapi.api.client.event.render.entity.EntityRendererRegisterEvent;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.client.texture.atlas.ExpandableAtlas;
import net.modificationstation.stationapi.api.event.block.entity.BlockEntityRegisterEvent;
import net.modificationstation.stationapi.api.event.entity.EntityRegisterEvent;
import net.modificationstation.stationapi.api.event.registry.*;
import net.modificationstation.stationapi.api.item.tool.ToolMaterialFactory;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.registry.DimensionContainer;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;
import net.modificationstation.stationapi.api.template.item.*;
import net.modificationstation.stationapi.api.util.Namespace;

import static net.danygames2014.tropicraft.entity.PoisonousFrogEntity.*;

@SuppressWarnings("unused")
public class Tropicraft {
    @Entrypoint.Namespace
    public static Namespace NAMESPACE;

    @ConfigRoot(value = "worldgen", visibleName = "Worldgen")
    public static final Config.WorldgenConfig WORLDGEN_CONFIG = new Config.WorldgenConfig();

    // Bamboo
    public static Block bambooShootBlock;
    public static Block bambooBundle;
    public static Block bambooPlanks;
    public static Block bambooStairs;
    public static Block bambooSlab;
    public static Block bambooFence;
    public static Block bambooFenceGate;
    public static Block bambooChest;
    // TODO : Bamboo Ladder
    // TODO : Bamboo Door
    // TODO : ???Bamboo Item Frame???
    public static Item bambooShootItem;
    public static Item bambooStickItem;
    public static Item bambooMugItem;
    // TODO : Bamboo Spear
    // TODO : Bamboo Fishing Rod
    public static Block tikiTorch;

    // Thatch
    public static Block thatchBundle;
    public static Block thatchBlock;
    public static Block thatchStairs;
    public static Block thatchSlab;
    public static Block thatchRoof;
    public static Block thatchFence;
    public static Block thatchFenceGate;

    // Palm
    public static Block palmLog;
    public static Block palmLeaves;
    public static Block palmSapling;
    public static Block palmPlanks;
    public static Block palmStairs;
    public static Block palmSlab;
    public static Block palmFence;
    public static Block palmFenceGate;
    public static Block coconut;
    public static Item coconutChunk;
    
    // Mahogany
    public static Block mahoganyLog;
    public static Block mahoganyLeaves;
    public static Block mahoganySapling;
    public static Block mahoganyPlanks;
    public static Block mahoganyStairs;
    public static Block mahoganySlab;
    public static Block mahoganyFence;
    public static Block mahoganyFenceGate;

    // Fruit Tree
    public static Block fruitTreeLeaves;
    public static Block grapefruitTreeLeaves;
    public static Block lemonTreeLeaves;
    public static Block limeTreeLeaves;
    public static Block orangeTreeLeaves;
    public static Block grapefruitTreeSapling;
    public static Block lemonTreeSapling;
    public static Block limeTreeSapling;
    public static Block orangeTreeSapling;
    public static Item grapefruit;
    public static Item lemon;
    public static Item lime;
    public static Item orange;

    // Chunk o' Head
    public static Block chunkOHead;
    public static Block chunkOSlab;
    public static Block chunkOStairs;

    // Sifter
    public static Block sifter;
    public static Block purifiedSand;

    // Flowers
    public static Block commelinaDiffusa;
    public static Block crocosmia;
    public static Block orchid;
    public static Block canna;
    public static Block anemone;
    public static Block orange_anthurium;
    public static Block red_anthurium;
    public static Block magic_mushroom;
    public static Block pathos;
    public static Block acai_vine;
    public static Block croton;
    public static Block dracaena;
    public static Block fern;
    public static Block foliage;
    public static Block bromeliad;
    public static Block iris;

    // World
    public static Block volcanoBlock;
    public static Item tropicsWaterBucket;
    public static Block tropicsWaterFlowingLiquidBlock;
    public static Block tropicsWaterStillLiquidBlock;
    public static Block temporaryLavaBlock;

    // Food & Drinks
    public static Block pineapple;
    public static Item pineappleCubes;
    public static Block frogBlock;
    public static Item frogLeg;
    public static Item cookedFrogLeg;
    public static Item pinaColada;
    public static Item fertilizer;

    // Mob Drops
    public static Item poisonousFrogSkin;
    
    // Equipment
    public static Item colorCloner;
    public static Item beachChair;
    public static Item coconutBomb;
    // TODO: Beach Floats
    // TODO: Beach Umbrella
    // TODO: Blow Gun
    // TODO: Fishing Net
    // TODO: Fish Bucket
    // TODO: Snorkel
    // TODO: Flippers
    // TODO: Dagger
    // TODO: Ashen Masks

    // Resources
    public static Block azuriteOre;
    public static Item azurite;
    
    public static Block eudialyteOre;
    public static Item eudialyteShard;
    public static Item eudialyteSword;
    public static Item eudialyteShovel;
    public static Item eudialytePickaxe;
    public static Item eudialyteAxe;
    public static Item eudialyteHoe;
    
    public static Block zirconOre;
    public static Item zirconCrystal;
    public static Item zirconSpear;
    public static Item zirconShovel;
    public static Item zirconPickaxe;
    public static Item zirconAxe;
    public static Item zirconHoe;
    
    // Scale
    public static Item scale;
    public static Item scaleHelmet;
    public static Item scaleChestplate;
    public static Item scaleLeggings;
    public static Item scaleBoots;

    // Ashen
    public static Item squareZordMask;
    public static Item hornMonkeyMask;
    public static Item oblongatronMask;
    public static Item headinatorMask;
    public static Item squareHornMask;
    public static Item screwAttackMask;
    public static Item theBrainMask;
    public static Item batBoyMask;
    public static Item invaderMask;
    public static Item mojoMask;
    public static Item warthogMask;
    public static Item theHeartMask;
    public static Item enigmaMask;

    // Records
    public static Item easternIslesRecord;
    public static Item buriedTreasureRecord;
    public static Item lowTideRecord;
    public static Item summeringRecord;
    public static Item theTribeRecord;
    public static Item tradeWindsRecord;

    // Shells & Pearls
    public static Item froxShell;
    public static Item pabShell;
    public static Item rubeShell;
    public static Item solonoxShell;
    public static Item starfishShell;
    public static Item whitePearl;
    public static Item blackPearl;

    @EventListener
    public void registerBlocks(BlockRegistryEvent event) {
        StationAPI.EVENT_BUS.post(new MaskRegisterEvent());

        // Bamboo
        bambooShootBlock = new BambooShootBlock(NAMESPACE.id("bamboo_shoot")).setTranslationKey(NAMESPACE, "bamboo_block").disableAutoItemRegistration().setSoundGroup(Block.DIRT_SOUND_GROUP);
        bambooBundle = new RotateableBlockTemplate(NAMESPACE.id("bamboo_bundle"), Material.WOOD).setTranslationKey(NAMESPACE, "bamboo_bundle").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        bambooPlanks = new TemplateBlock(NAMESPACE.id("bamboo_planks"), Material.WOOD).setTranslationKey(NAMESPACE, "bamboo_planks").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        bambooStairs = new StairsBlockTemplate(NAMESPACE.id("bamboo_stairs"), bambooBundle).setTranslationKey(NAMESPACE, "bamboo_stairs").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        bambooSlab = new SlabBlockTemplate(NAMESPACE.id("bamboo_slab"), bambooBundle).setTranslationKey(NAMESPACE, "bamboo_slab").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        bambooFence = new FenceBlockTemplate(NAMESPACE.id("bamboo_fence"), bambooBundle).setTranslationKey(NAMESPACE, "bamboo_fence").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        bambooFenceGate = new FenceGateBlockTemplate(NAMESPACE.id("bamboo_fence_gate"), bambooBundle).setTranslationKey(NAMESPACE, "bamboo_fence_gate").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        bambooChest = new BambooChestBlock(NAMESPACE.id("bamboo_chest")).setTranslationKey(NAMESPACE, "bamboo_chest").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        tikiTorch = new TikiTorchBlock(NAMESPACE.id("tiki_torch")).setTranslationKey(NAMESPACE, "tiki_torch").setHardness(0.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);

        // Thatch
        thatchBundle = new RotateableBlockTemplate(NAMESPACE.id("thatch_bundle"), Material.WOOD).setTranslationKey(NAMESPACE, "thatch_bundle").setHardness(0.1F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        thatchBlock = new TemplateBlock(NAMESPACE.id("thatch_block"), Material.WOOD).setTranslationKey(NAMESPACE, "thatch_block").setHardness(0.1F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        thatchStairs = new StairsBlockTemplate(NAMESPACE.id("thatch_stairs"), thatchBlock).setTranslationKey(NAMESPACE.id("thatch_stairs")).setHardness(0.1F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        thatchSlab = new SlabBlockTemplate(NAMESPACE.id("thatch_slab"), thatchBlock).setTranslationKey(NAMESPACE.id("thatch_slab")).setHardness(0.1F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        thatchRoof = new StairsBlockTemplate(NAMESPACE.id("thatch_roof"), thatchBlock).setTranslationKey(NAMESPACE.id("thatch_roof")).setHardness(0.1F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        thatchFence = new FenceBlockTemplate(NAMESPACE.id("thatch_fence"), thatchBlock).setTranslationKey(NAMESPACE, "thatch_fence").setHardness(0.1F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        thatchFenceGate = new FenceGateBlockTemplate(NAMESPACE.id("thatch_fence_gate"), thatchBlock).setTranslationKey(NAMESPACE, "thatch_fence_gate").setHardness(0.1F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);

        // Palm
        palmLog = new RotateableBlockTemplate(NAMESPACE.id("palm_log"), Material.WOOD).setTranslationKey(NAMESPACE, "palm_log").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        palmLeaves = new PalmLeavesBlock(NAMESPACE.id("palm_leaves"), Material.LEAVES).setTranslationKey(NAMESPACE, "palm_leaves").setHardness(0.2F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        palmSapling = new PalmSaplingBlock(NAMESPACE.id("palm_sapling"), Material.PLANT).setTranslationKey(NAMESPACE, "palm_sapling").setHardness(0.0F).setResistance(0.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        palmPlanks = new TemplateBlock(NAMESPACE.id("palm_planks"), Material.WOOD).setTranslationKey(NAMESPACE, "palm_planks").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        palmStairs = new StairsBlockTemplate(NAMESPACE.id("palm_stairs"), palmPlanks).setTranslationKey(NAMESPACE, "palm_stairs").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        palmSlab = new SlabBlockTemplate(NAMESPACE.id("palm_slab"), palmPlanks).setTranslationKey(NAMESPACE, "palm_slab").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        palmFence = new FenceBlockTemplate(NAMESPACE.id("palm_fence"), palmPlanks).setTranslationKey(NAMESPACE, "palm_fence").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        palmFenceGate = new FenceGateBlockTemplate(NAMESPACE.id("palm_fence_gate"), palmPlanks).setTranslationKey(NAMESPACE, "palm_fence_gate").setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        coconut = new CoconutBlock(NAMESPACE.id("coconut"), Material.WOOD).setTranslationKey(NAMESPACE, "coconut").setHardness(0.5F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);

        // Mahogany
        mahoganyLog = new RotateableBlockTemplate(NAMESPACE.id("mahogany_log"), Material.WOOD).setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        mahoganyLeaves = new MahoganyLeavesBlock(NAMESPACE.id("mahogany_leaves")).setHardness(0.2F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        mahoganySapling = new MahoganySaplingBlock(NAMESPACE.id("mahogany_sapling"), Material.PLANT).setHardness(0.0F).setResistance(0.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        mahoganyPlanks = new TemplateBlock(NAMESPACE.id("mahogany_planks"), Material.WOOD).setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        mahoganyStairs = new StairsBlockTemplate(NAMESPACE.id("mahogany_stairs"), palmPlanks).setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        mahoganySlab = new SlabBlockTemplate(NAMESPACE.id("mahogany_slab"), palmPlanks).setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        mahoganyFence = new FenceBlockTemplate(NAMESPACE.id("mahogany_fence"), palmPlanks).setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        mahoganyFenceGate = new FenceGateBlockTemplate(NAMESPACE.id("mahogany_fence_gate"), palmPlanks).setHardness(1.0F).setResistance(0.1F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        
        // Fruit Trees
        fruitTreeLeaves = new FruitTreeLeavesBlock(NAMESPACE.id("fruit_tree_leaves"), FruitTreeVariant.GENERIC).setTranslationKey(NAMESPACE, "fruit_tree_leaves").setHardness(0.2F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        grapefruitTreeLeaves = new FruitTreeLeavesBlock(NAMESPACE.id("grapefruit_tree_leaves"), FruitTreeVariant.GRAPEFRUIT).setTranslationKey(NAMESPACE, "grapefruit_tree_leaves").setHardness(0.2F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        lemonTreeLeaves = new FruitTreeLeavesBlock(NAMESPACE.id("lemon_tree_leaves"), FruitTreeVariant.LEMON).setTranslationKey(NAMESPACE, "lemon_tree_leaves").setHardness(0.2F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        limeTreeLeaves = new FruitTreeLeavesBlock(NAMESPACE.id("lime_tree_leaves"), FruitTreeVariant.LIME).setTranslationKey(NAMESPACE, "lime_tree_leaves").setHardness(0.2F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        orangeTreeLeaves = new FruitTreeLeavesBlock(NAMESPACE.id("orange_tree_leaves"), FruitTreeVariant.ORANGE).setTranslationKey(NAMESPACE, "orange_tree_leaves").setHardness(0.2F).setResistance(0.1F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        grapefruitTreeSapling = new FruitTreeSaplingBlock(NAMESPACE.id("grapefruit_tree_sapling"), Material.PLANT, FruitTreeVariant.GRAPEFRUIT).setTranslationKey(NAMESPACE, "grapefruit_tree_sapling").setHardness(0.0F).setResistance(0.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        lemonTreeSapling = new FruitTreeSaplingBlock(NAMESPACE.id("lemon_tree_sapling"), Material.PLANT, FruitTreeVariant.LEMON).setTranslationKey(NAMESPACE, "lemon_tree_sapling").setHardness(0.0F).setResistance(0.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        limeTreeSapling = new FruitTreeSaplingBlock(NAMESPACE.id("lime_tree_sapling"), Material.PLANT, FruitTreeVariant.LIME).setTranslationKey(NAMESPACE, "lime_tree_sapling").setHardness(0.0F).setResistance(0.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);
        orangeTreeSapling = new FruitTreeSaplingBlock(NAMESPACE.id("orange_tree_sapling"), Material.PLANT, FruitTreeVariant.ORANGE).setTranslationKey(NAMESPACE, "orange_tree_sapling").setHardness(0.0F).setResistance(0.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);

        // Chunk o' Head
        chunkOHead = new TemplateBlock(NAMESPACE.id("chunk_o_head"), Material.STONE).setTranslationKey(NAMESPACE, "chunk_o_head").setHardness(2.0F).setResistance(30.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        chunkOSlab = new SlabBlockTemplate(NAMESPACE.id("chunk_o_slab"), chunkOHead).setTranslationKey(NAMESPACE, "chunk_o_slab").setHardness(2.0F).setResistance(30.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        chunkOStairs = new StairsBlockTemplate(NAMESPACE.id("chunk_o_stairs"), chunkOHead).setTranslationKey(NAMESPACE, "chunk_o_stairs").setHardness(2.0F).setResistance(30.0F).setSoundGroup(Block.STONE_SOUND_GROUP);

        // Flowers
        commelinaDiffusa = new FlowerBlock(NAMESPACE.id("commelina_diffusa")).setTranslationKey(NAMESPACE, "commelina_diffusa").setSoundGroup(Block.DIRT_SOUND_GROUP);
        crocosmia = new FlowerBlock(NAMESPACE.id("crocosmia")).setTranslationKey(NAMESPACE, "crocosmia").setSoundGroup(Block.DIRT_SOUND_GROUP);
        orchid = new FlowerBlock(NAMESPACE.id("orchid")).setTranslationKey(NAMESPACE, "orchid").setSoundGroup(Block.DIRT_SOUND_GROUP);
        canna = new FlowerBlock(NAMESPACE.id("canna")).setTranslationKey(NAMESPACE, "canna").setSoundGroup(Block.DIRT_SOUND_GROUP);
        anemone = new FlowerBlock(NAMESPACE.id("anemone")).setTranslationKey(NAMESPACE, "anemone").setSoundGroup(Block.DIRT_SOUND_GROUP);
        orange_anthurium = new FlowerBlock(NAMESPACE.id("orange_anthurium")).setTranslationKey(NAMESPACE, "orange_anthurium").setSoundGroup(Block.DIRT_SOUND_GROUP);
        red_anthurium = new FlowerBlock(NAMESPACE.id("red_anthurium")).setTranslationKey(NAMESPACE, "red_anthurium").setSoundGroup(Block.DIRT_SOUND_GROUP);
        magic_mushroom = new FlowerBlock(NAMESPACE.id("magic_mushroom")).setTranslationKey(NAMESPACE, "magic_mushroom").setSoundGroup(Block.DIRT_SOUND_GROUP);
        pathos = new FlowerBlock(NAMESPACE.id("pathos")).setTranslationKey(NAMESPACE, "pathos").setSoundGroup(Block.DIRT_SOUND_GROUP);
        acai_vine = new FlowerBlock(NAMESPACE.id("acai_vine")).setTranslationKey(NAMESPACE, "acai_vine").setSoundGroup(Block.DIRT_SOUND_GROUP);
        croton = new FlowerBlock(NAMESPACE.id("croton")).setTranslationKey(NAMESPACE, "croton").setSoundGroup(Block.DIRT_SOUND_GROUP);
        dracaena = new FlowerBlock(NAMESPACE.id("dracaena")).setTranslationKey(NAMESPACE, "dracaena").setSoundGroup(Block.DIRT_SOUND_GROUP);
        fern = new FlowerBlock(NAMESPACE.id("fern")).setTranslationKey(NAMESPACE, "fern").setSoundGroup(Block.DIRT_SOUND_GROUP);
        foliage = new FlowerBlock(NAMESPACE.id("foliage")).setTranslationKey(NAMESPACE, "foliage").setSoundGroup(Block.DIRT_SOUND_GROUP);
        bromeliad = new FlowerBlock(NAMESPACE.id("bromeliad")).setTranslationKey(NAMESPACE, "bromeliad").setSoundGroup(Block.DIRT_SOUND_GROUP);
        iris = new TallFlowerBlock(NAMESPACE.id("iris")).setTranslationKey(NAMESPACE, "iris").setSoundGroup(Block.DIRT_SOUND_GROUP);

        // Pineapple
        pineapple = new PineappleBlock(NAMESPACE.id("pineapple")).setTranslationKey(NAMESPACE, "pineapple").setSoundGroup(Block.DIRT_SOUND_GROUP);

        // Frog
        frogBlock = new FrogBlock(NAMESPACE.id("frog_block")).setTranslationKey(NAMESPACE, "frog_block").setHardness(1.0F).setSoundGroup(Block.DIRT_SOUND_GROUP);

        // Sifter
        sifter = new SifterBlock(NAMESPACE.id("sifter")).setTranslationKey(NAMESPACE, "sifter").setHardness(1.0F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        purifiedSand = new PurifiedSandBlock(NAMESPACE.id("purified_sand"), 18).setTranslationKey(NAMESPACE, "purified_sand").setHardness(0.5F).setSoundGroup(Block.SAND_SOUND_GROUP); // Falling texture is just regular sand, better than nothing

        // Resources
        azuriteOre = new AzuriteOreBlock(NAMESPACE.id("azurite_ore"), Material.STONE).setTranslationKey(NAMESPACE, "azurite_ore").setHardness(4.3F).setResistance(3.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        eudialyteOre = new EudialyteOreBlock(NAMESPACE.id("eudialyte_ore"), Material.STONE).setTranslationKey(NAMESPACE, "eudialyte_ore").setHardness(2.1F).setResistance(5.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        zirconOre = new ZirconOreBlock(NAMESPACE.id("zircon_ore"), Material.STONE).setTranslationKey(NAMESPACE, "zircon_ore").setHardness(3.2F).setResistance(3.0F).setSoundGroup(Block.STONE_SOUND_GROUP);
        
        // World
        volcanoBlock = new VolcanoBlock(NAMESPACE.id("volcano"));
        tropicsWaterFlowingLiquidBlock = new TropicsWaterFlowingLiquidBlock(NAMESPACE.id("tropics_water_flowing")).setHardness(100.0F).setOpacity(1).disableTrackingStatistics().ignoreMetaUpdates();
        tropicsWaterStillLiquidBlock = new TropicsWaterStillLiquidBlock(NAMESPACE.id("tropics_water_still")).setHardness(100.0F).setOpacity(1).disableTrackingStatistics().ignoreMetaUpdates();
        temporaryLavaBlock = new TemporaryLavaBlock(NAMESPACE.id("temporary_lava"));
    }

    @EventListener
    public void registerItems(ItemRegistryEvent event) {
        // Bamboo
        bambooShootItem = new BlockStateItem(NAMESPACE.id("bamboo_shoot"), bambooShootBlock.getDefaultState()).setTranslationKey(NAMESPACE, "bamboo");
        bambooStickItem = new TemplateItem(NAMESPACE.id("bamboo_stick")).setTranslationKey(NAMESPACE, "bamboo_stick");

        // Coconut
        coconutChunk = new TemplateStackableFoodItem(NAMESPACE.id("coconut_chunk"), 1, false, 16).setTranslationKey(NAMESPACE, "coconut_chunk");

        // Pineapple
        pineappleCubes = new TemplateStackableFoodItem(NAMESPACE.id("pineapple_cubes"), 1, false, 16).setTranslationKey(NAMESPACE, "pineapple_cubes");

        // Drinks
        bambooMugItem = new TemplateItem(NAMESPACE.id("bamboo_mug")).setTranslationKey(NAMESPACE, "bamboo_mug");
        pinaColada = new PinaColadaItem(NAMESPACE.id("pina_colada")).setTranslationKey(NAMESPACE, "pina_colada");

        // Food
        frogLeg = new TemplateItem(NAMESPACE.id("frog_leg")).setTranslationKey(NAMESPACE, "frog_leg");
        cookedFrogLeg = new TemplateStackableFoodItem(NAMESPACE.id("cooked_frog_leg"), 3, true, 16).setTranslationKey(NAMESPACE, "cooked_frog_leg");
        grapefruit = new TemplateFoodItem(NAMESPACE.id("grapefruit"), 4, false).setMaxCount(4);
        lemon = new TemplateFoodItem(NAMESPACE.id("lemon"), 4, false).setMaxCount(4);
        lime = new TemplateFoodItem(NAMESPACE.id("lime"), 4, false).setMaxCount(4);
        orange = new TemplateFoodItem(NAMESPACE.id("orange"), 4, false).setMaxCount(4);
        
        // Farming
        fertilizer = new FertilizerItem(NAMESPACE.id("fertilizer"));

        // Beach Equipment
        tropicsWaterBucket = new TemplateBucketItem(NAMESPACE.id("tropics_water_bucket"), tropicsWaterFlowingLiquidBlock.id);
        colorCloner = new ColorClonerItem(NAMESPACE.id("color_cloner")).setTranslationKey(NAMESPACE, "color_cloner");
        beachChair = new BeachChairItem(NAMESPACE.id("beach_chair")).setTranslationKey(NAMESPACE, "beach_chair");
        coconutBomb = new CoconutBombItem(NAMESPACE.id("coconut_bomb"));

        // Mob Drops
        poisonousFrogSkin = new TemplateItem(NAMESPACE.id("poisonous_frog_skin")).setTranslationKey(NAMESPACE, "poisonous_frog_skin");
        
        // Resources & Tools
        ToolMaterial eudialyteToolMaterial = ToolMaterialFactory.create("eudialyte", 1, 180, 5.75F, 1);
        ToolMaterial zirconToolMaterial = ToolMaterialFactory.create("zircon", 3, 131, 6.5F, 2);
        
        azurite = new TemplateItem(NAMESPACE.id("azurite"));
        eudialyteShard = new TemplateItem(NAMESPACE.id("eudialyte_shard"));
        eudialyteSword = new TemplateSwordItem(NAMESPACE.id("eudialyte_sword"), eudialyteToolMaterial);
        eudialyteShovel = new TemplateShovelItem(NAMESPACE.id("eudialyte_shovel"), eudialyteToolMaterial);
        eudialytePickaxe = new TemplatePickaxeItem(NAMESPACE.id("eudialyte_pickaxe"), eudialyteToolMaterial);
        eudialyteAxe = new TemplateAxeItem(NAMESPACE.id("eudialyte_axe"), eudialyteToolMaterial);
        eudialyteHoe = new TemplateHoeItem(NAMESPACE.id("eudialyte_hoe"), eudialyteToolMaterial);
        
        zirconCrystal = new TemplateItem(NAMESPACE.id("zircon_crystal"));
        zirconSpear = new TemplateSwordItem(NAMESPACE.id("zircon_spear"), zirconToolMaterial);
        zirconShovel = new TemplateShovelItem(NAMESPACE.id("zircon_shovel"), zirconToolMaterial);
        zirconPickaxe = new TemplatePickaxeItem(NAMESPACE.id("zircon_pickaxe"), zirconToolMaterial);
        zirconAxe = new TemplateAxeItem(NAMESPACE.id("zircon_axe"), zirconToolMaterial);
        zirconHoe = new TemplateHoeItem(NAMESPACE.id("zircon_hoe"), zirconToolMaterial);

        // Iguana
        scale = new TemplateItem(NAMESPACE.id("scale")).setTranslationKey(NAMESPACE, "scale");
        scaleHelmet = new ScaleArmorItem(NAMESPACE.id("scale_helmet"), 2, 0).setTranslationKey(NAMESPACE, "scale_helmet");
        scaleChestplate = new ScaleArmorItem(NAMESPACE.id("scale_chestplate"), 2, 1).setTranslationKey(NAMESPACE, "scale_chestplate");
        scaleLeggings = new ScaleArmorItem(NAMESPACE.id("scale_leggings"), 2, 2).setTranslationKey(NAMESPACE, "scale_leggings");
        scaleBoots = new ScaleArmorItem(NAMESPACE.id("scale_boots"), 2, 3).setTranslationKey(NAMESPACE, "scale_boots");

        // Ashen
        squareZordMask = new MaskItem(NAMESPACE.id("square_zord_mask"), MaskListener.squareZordMask);
        hornMonkeyMask = new MaskItem(NAMESPACE.id("horn_monkey_mask"), MaskListener.hornMonkeyMask);
        oblongatronMask = new MaskItem(NAMESPACE.id("oblongatron_mask"), MaskListener.oblongatronMask);
        headinatorMask = new MaskItem(NAMESPACE.id("headinator_mask"), MaskListener.headinatorMask);
        squareHornMask = new MaskItem(NAMESPACE.id("square_horn_mask"), MaskListener.squareHornMask);
        screwAttackMask = new MaskItem(NAMESPACE.id("screw_attack_mask"), MaskListener.screwAttackMask);
        theBrainMask = new MaskItem(NAMESPACE.id("the_brain_mask"), MaskListener.theBrainMask);
        batBoyMask = new MaskItem(NAMESPACE.id("bat_boy_mask"), MaskListener.batBoyMask);
        invaderMask = new MaskItem(NAMESPACE.id("invader_mask"), MaskListener.invaderMask);
        mojoMask = new MaskItem(NAMESPACE.id("mojo_mask"), MaskListener.mojoMask);
        warthogMask = new MaskItem(NAMESPACE.id("warthog_mask"), MaskListener.warthogMask);
        theHeartMask = new MaskItem(NAMESPACE.id("the_heart_mask"), MaskListener.theHeartMask);
        enigmaMask = new MaskItem(NAMESPACE.id("enigma_mask"), MaskListener.enigmaMask);

        // Records
        easternIslesRecord = new TropiRecordItem(NAMESPACE.id("eastern_isles_record"), "tropicraft:eastern_isles", "Frox - Eastern Isles").setTranslationKey(NAMESPACE.id("eastern_isles_record"));
        buriedTreasureRecord = new TropiRecordItem(NAMESPACE.id("buried_treasure_record"), "tropicraft:buried_treasure", "Punchaface - Buried Treasure").setTranslationKey(NAMESPACE.id("buried_treasure_record"));
        lowTideRecord = new TropiRecordItem(NAMESPACE.id("low_tide_record"), "tropicraft:low_tide", "Punchaface - Low Tide").setTranslationKey(NAMESPACE.id("low_tide_record"));
        summeringRecord = new TropiRecordItem(NAMESPACE.id("summering_record"), "tropicraft:summering", "Billy Christiansen - Summering").setTranslationKey(NAMESPACE.id("summering_record"));
        theTribeRecord = new TropiRecordItem(NAMESPACE.id("the_tribe_record"), "tropicraft:the_tribe", "Emile Van Krieken - The Tribe").setTranslationKey(NAMESPACE.id("the_tribe_record"));
        tradeWindsRecord = new TropiRecordItem(NAMESPACE.id("trade_winds_record"), "tropicraft:trade_winds", "Frox - Trade Winds").setTranslationKey(NAMESPACE.id("trade_winds_record"));

        // Shells and Pearls
        froxShell = new ShellItem(NAMESPACE.id("frox_shell")).setTranslationKey(NAMESPACE, "frox_shell");
        pabShell = new ShellItem(NAMESPACE.id("pab_shell")).setTranslationKey(NAMESPACE, "pab_shell");
        rubeShell = new ShellItem(NAMESPACE.id("rube_shell")).setTranslationKey(NAMESPACE, "rube_shell");
        solonoxShell = new ShellItem(NAMESPACE.id("solonox_shell")).setTranslationKey(NAMESPACE, "solonox_shell");
        starfishShell = new ShellItem(NAMESPACE.id("starfish_shell")).setTranslationKey(NAMESPACE, "starfish_shell");
        whitePearl = new TemplateItem(NAMESPACE.id("white_pearl")).setTranslationKey(NAMESPACE, "white_pearl");
        blackPearl = new TemplateItem(NAMESPACE.id("black_pearl")).setTranslationKey(NAMESPACE, "black_pearl");

    }

    @EventListener
    public void registerDimension(DimensionRegistryEvent event) {
        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            //event.registry.register(NAMESPACE.id("old_old_tropics"), new DimensionContainer<>(OldOldTropicsDimension::new));
            //event.registry.register(NAMESPACE.id("old_tropics"), new DimensionContainer<>(OldTropicsDimension::new));
            event.registry.register(NAMESPACE.id("tropics"), new DimensionContainer<>(TropicsDimension::new));
        }
    }

    @EventListener
    public void registerEntities(EntityRegisterEvent event) {
        event.register(NAMESPACE.id("beach_chair"), BeachChairEntity.class);
        event.register(NAMESPACE.id("iguana"), IguanaEntity.class);
        event.register(NAMESPACE.id("eih"), EIHEntity.class);
        event.register(NAMESPACE.id("frog"), FrogEntity.class);
        event.register(NAMESPACE.id("red_poison_frog"), RedPoisonousFrogEntity.class);
        event.register(NAMESPACE.id("blue_poison_frog"), BluePoisonousFrogEntity.class);
        event.register(NAMESPACE.id("yellow_poison_frog"), YellowPoisonousFrogEntity.class);
        event.register(NAMESPACE.id("poison_blot"), PoisonBlotEntity.class);
        event.register(NAMESPACE.id("tropicreeper"), TropiCreeperEntity.class);
        event.register(NAMESPACE.id("tropiskeleton"), TropiSkeletonEntity.class);
        event.register(NAMESPACE.id("lava_ball"), LavaBallEntity.class);
        event.register(NAMESPACE.id("coconut_bomb"), CoconutBombEntity.class);
        event.register(NAMESPACE.id("falling_block"), TropicraftFallingBlockEntity.class);
        event.register(NAMESPACE.id("lost_mask"), LostMaskEntity.class);
    }

    @EventListener
    public void registerEntityHandlers(EntityHandlerRegistryEvent event) {
        event.register(NAMESPACE.id("beach_chair"), BeachChairEntity::new);
        event.register(NAMESPACE.id("poison_blot"), PoisonBlotEntity::new);
        event.register(NAMESPACE.id("coconut_bomb"), CoconutBombEntity::new);
        event.register(NAMESPACE.id("falling_block"), TropicraftFallingBlockEntity::new);
        event.register(NAMESPACE.id("lost_mask"), LostMaskEntity::new);
    }

    @EventListener
    public void registerMobHandlers(MobHandlerRegistryEvent event) {
        event.register(NAMESPACE.id("iguana"), IguanaEntity::new);
        event.register(NAMESPACE.id("eih"), EIHEntity::new);
        event.register(NAMESPACE.id("frog"), FrogEntity::new);
        event.register(NAMESPACE.id("red_poison_frog"), RedPoisonousFrogEntity::new);
        event.register(NAMESPACE.id("blue_poison_frog"), BluePoisonousFrogEntity::new);
        event.register(NAMESPACE.id("yellow_poison_frog"), YellowPoisonousFrogEntity::new);
        event.register(NAMESPACE.id("tropicreeper"), TropiCreeperEntity::new);
        event.register(NAMESPACE.id("tropiskeleton"), TropiSkeletonEntity::new);
    }

    @Environment(EnvType.CLIENT)
    @EventListener
    public void registerEntityRenderer(EntityRendererRegisterEvent event) {
        event.register(BeachChairEntity.class, new BeachChairRenderer());
        event.register(IguanaEntity.class, new IguanaRenderer());
        event.register(EIHEntity.class, new EIHRenderer());
        event.register(FrogEntity.class, new FrogRenderer(FrogType.GREEN));
        event.register(RedPoisonousFrogEntity.class, new FrogRenderer(FrogType.RED));
        event.register(BluePoisonousFrogEntity.class, new FrogRenderer(FrogType.BLUE));
        event.register(YellowPoisonousFrogEntity.class, new FrogRenderer(FrogType.YELLOW));
        event.register(PoisonBlotEntity.class, new PoisonBlotRenderer());
        event.register(TropiCreeperEntity.class, new TropiCreeperRenderer());
        event.register(TropiSkeletonEntity.class, new TropiSkeletonRenderer());
        event.register(LavaBallEntity.class, new LavaBallRenderer());
        event.register(CoconutBombEntity.class, new CoconutBombRenderer());
        event.register(TropicraftFallingBlockEntity.class, new TropicraftFallingBlockRenderer());
        event.register(LostMaskEntity.class, new LostMaskRenderer());
    }

    @EventListener
    public void registerBlockEntity(BlockEntityRegisterEvent event) {
        event.register(NAMESPACE.id("sifter"), SifterBlockEntity.class);
        event.register(NAMESPACE.id("volcano"), VolcanoBlockEntity.class);
    }

    @Environment(EnvType.CLIENT)
    @EventListener
    public void registerBlockEntityRenderer(BlockEntityRendererRegisterEvent event) {
        event.register(SifterBlockEntity.class, new SifterBlockEntityRenderer());
    }

    @EventListener
    public void sendSiftingRecipeRegisterEvent(AfterBlockAndItemRegisterEvent event) {
        StationAPI.EVENT_BUS.post(new SiftingRecipeRegisterEvent());
    }

    @Environment(EnvType.CLIENT)
    @EventListener
    public void onTextureRegister(TextureRegisterEvent event) {
        ExpandableAtlas atlas = Atlases.getTerrain();

        TropicraftAchievements.achievementPage.updateTextures(atlas);
    }
}
