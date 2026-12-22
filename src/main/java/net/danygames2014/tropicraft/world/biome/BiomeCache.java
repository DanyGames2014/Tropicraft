package net.danygames2014.tropicraft.world.biome;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.danygames2014.tropicraft.world.biome.source.TropicsBiomeSource;
import net.minecraft.world.biome.Biome;

import java.util.ArrayList;
import java.util.List;

public class BiomeCache {
    private final TropicsBiomeSource source;
    private long timeOfLastCleanUp = 0L;
    private Long2ObjectOpenHashMap entriesByChunkPos = new Long2ObjectOpenHashMap();
    private List entries = new ArrayList();

    public BiomeCache(TropicsBiomeSource source) {
        this.source = source;
    }

    public Entry getEntry(int x, int z) {
        x >>= 4;
        z >>= 4;
        long l = (long)x & 4294967295L | ((long)z & 4294967295L) << 32;
        Entry entry = (Entry)this.entriesByChunkPos.get(l);
        if (entry == null) {
            entry = new Entry(this, x, z);
            this.entriesByChunkPos.put(l, entry);
            this.entries.add(entry);
        }

        entry.timeOfCreation = System.currentTimeMillis();
        return entry;
    }

    public Biome getBiome(int x, int z) {
        return this.getEntry(x, z).getBiome(x, z);
    }

    public void tick() {
        long l = System.currentTimeMillis();
        long m = l - this.timeOfLastCleanUp;
        if (m > 7500L || m < 0L) {
            this.timeOfLastCleanUp = l;

            for(int i = 0; i < this.entries.size(); ++i) {
                Entry entry = (Entry)this.entries.get(i);
                long n = l - entry.timeOfCreation;
                if (n > 30000L || n < 0L) {
                    this.entries.remove(i--);
                    long o = (long)entry.chunkX & 4294967295L | ((long)entry.chunkZ & 4294967295L) << 32;
                    this.entriesByChunkPos.remove(o);
                }
            }
        }

    }

    public TropicraftBiome[] getBiomes(int x, int z) {
        return this.getEntry(x, z).biomes;
    }

    public class Entry {
        public float[] temperatures = new float[256];
        public float[] downfalls = new float[256];
        public TropicraftBiome[] biomes = new TropicraftBiome[256];
        public int chunkX;
        public int chunkZ;
        public long timeOfCreation;

        public Entry(BiomeCache biomeCache, int chunkX, int chunkZ) {
            this.chunkX = chunkX;
            this.chunkZ = chunkZ;
            biomeCache.source.getTemperatures(this.temperatures, chunkX << 4, chunkZ << 4, 16, 16);
            biomeCache.source.getDownfalls(this.downfalls, chunkX << 4, chunkZ << 4, 16, 16);
            biomeCache.source.getBiomes(this.biomes, chunkX << 4, chunkZ << 4, 16, 16, false);
        }

        public Biome getBiome(int x, int z) {
            return this.biomes[x & 15 | (z & 15) << 4];
        }
    }
}
