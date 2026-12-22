package net.danygames2014.tropicraft.world.biome.layer;

public abstract class BiomeLayer {
    protected BiomeLayer parent;

    private long worldSeed;
    private long chunkSeed;
    private long seed;

    public BiomeLayer(long seed) {
        this.seed = seed;

        this.seed *= this.seed * 6364136223846793005L + 1442695040888963407L;
        this.seed += seed;
        this.seed *= this.seed * 6364136223846793005L + 1442695040888963407L;
        this.seed += seed;
        this.seed *= this.seed * 6364136223846793005L + 1442695040888963407L;
        this.seed += seed;
    }

    public void setWorldSeed(long worldSeed) {
        this.worldSeed = worldSeed;

        if (this.parent != null) {
            this.parent.setWorldSeed(worldSeed);
        }

        this.worldSeed *= this.worldSeed * 6364136223846793005L + 1442695040888963407L;
        this.worldSeed += this.seed;
        this.worldSeed *= this.worldSeed * 6364136223846793005L + 1442695040888963407L;
        this.worldSeed += this.seed;
        this.worldSeed *= this.worldSeed * 6364136223846793005L + 1442695040888963407L;
        this.worldSeed += this.seed;
    }

    public void setChunkSeed(long chunkX, long chunkZ) {
        this.chunkSeed = this.worldSeed;

        this.chunkSeed *= this.chunkSeed * 6364136223846793005L + 1442695040888963407L;
        this.chunkSeed += chunkX;
        this.chunkSeed *= this.chunkSeed * 6364136223846793005L + 1442695040888963407L;
        this.chunkSeed += chunkZ;
        this.chunkSeed *= this.chunkSeed * 6364136223846793005L + 1442695040888963407L;
        this.chunkSeed += chunkX;
        this.chunkSeed *= this.chunkSeed * 6364136223846793005L + 1442695040888963407L;
        this.chunkSeed += chunkZ;
    }

    protected int nextInt(int bound) {
        int i = (int)((this.chunkSeed >> 24) % (long)bound);
        if (i < 0) {
            i += bound;
        }

        this.chunkSeed *= this.chunkSeed * 6364136223846793005L + 1442695040888963407L;
        this.chunkSeed += this.worldSeed;
        return i;
    }

    public abstract int[] getArea(int x, int z, int sizeX, int sizeZ);
}
