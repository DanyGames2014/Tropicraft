package net.danygames2014.tropicraft.world.biome.layer;

public class TropicraftBiomeLayers {
    public static BiomeLayer[] getLayers(long seed) {
        BiomeLayer obj = new TropicsIslandBiomeLayer(1L);
        BiomeLayer var9 = new FuzzyZoomBiomeLayer(2000L, obj);
        obj = new TropicsExpandBiomeLayer(1L, var9);
        BiomeLayer var11 = new NormalZoomBiomeLayer(2001L, obj);
        obj = new TropicsExpandBiomeLayer(2L, var11);
        BiomeLayer var13 = new NormalZoomBiomeLayer(2002L, obj);
        obj = new TropicsExpandBiomeLayer(3L, var13);
        byte zoomFactor = 2;
        BiomeLayer obj1 = NormalZoomBiomeLayer.zoom(1000L, obj, 0);
        obj1 = NormalZoomBiomeLayer.zoom(1000L, obj1, zoomFactor + 2);
        obj1 = new TropicsRiverBiomeLayer(1L, obj1);
        BiomeLayer var17 = new SmoothBiomeLayer(1000L, obj1);
        BiomeLayer obj2 = obj;
        obj2 = new TropicsAddBiomesBiomeLayer(200L, obj2);
        obj2 = new TropicsAddRainforestBiomesBiomeLayer(100L, obj2);
        obj2 = new TropicsSmallIslandsBiomeLayer(100L, obj2);
        obj2 = new TropicsLakesBiomeLayer(100L, obj2);
        obj2 = NormalZoomBiomeLayer.zoom(1000L, obj2, 2);
        BiomeLayer obj3 = new TemperatureBiomeLayer(obj2);
        BiomeLayer obj4 = new DownfallBiomeLayer(obj2);

        for (int i = 0; i < zoomFactor; i++) {
            obj2 = new NormalZoomBiomeLayer(1000 + i, obj2);
            obj3 = new SmoothZoomBiomeLayer(1000 + i, obj3);
            obj3 = new TemperatureMixBiomeLayer(obj3, obj2, i);
            obj4 = new SmoothZoomBiomeLayer(1000 + i, obj4);
            obj4 = new DownfallMixBiomeLayer(obj4, obj2, i);
        }

        BiomeLayer var23 = new SmoothBiomeLayer(1000L, obj2);
        obj2 = new TropicsRiverMixBiomeLayer(100L, var23, var17);
        obj2 = new TropicsBeachBiomeLayer(1L, obj2);
        obj3 = SmoothZoomBiomeLayer.zoom(1000L, obj3, 2);
        obj4 = SmoothZoomBiomeLayer.zoom(1000L, obj4, 2);
        VoronoiZoomBiomeLayer genlayerzoomvoronoi = new VoronoiZoomBiomeLayer(10L, obj2);
        obj2.setWorldSeed(seed);
        obj3.setWorldSeed(seed);
        obj4.setWorldSeed(seed);
        genlayerzoomvoronoi.setWorldSeed(seed);
        return new BiomeLayer[]{obj2, genlayerzoomvoronoi, obj3, obj4};
    }
}
