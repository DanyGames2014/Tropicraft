package net.danygames2014.tropicraft.world.gen;

import net.danygames2014.tropicraft.world.biome.TropicraftBiome;
import net.minecraft.block.Block;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TropicsCaveCarver{
    protected int range = 8;
    protected Random random = new Random();
    public List<int[]> possibleTopWater = new ArrayList<>();
    public World world;

    public void carve(ChunkSource source, World world, int chunkX, int chunkZ, int[] blocks) {
        this.world = world;
        int var6 = this.range;
        this.random.setSeed(world.getSeed());
        long var7 = this.random.nextLong() / 2L * 2L + 1L;
        long var9 = this.random.nextLong() / 2L * 2L + 1L;

        for(int var11 = chunkX - var6; var11 <= chunkX + var6; ++var11) {
            for(int var12 = chunkZ - var6; var12 <= chunkZ + var6; ++var12) {
                this.random.setSeed(((long)var11 * var7 + (long)var12 * var9) ^ world.getSeed());
                this.carve(world, var11, var12, chunkX, chunkZ, blocks);
            }
        }
    }

    protected void carve(World world, int startChunkX, int startChunkZ, int chunkX, int chunkZ, int[] blocks) {
        int i1 = this.random.nextInt(8) + 4;
        if (this.random.nextInt(20) != 0) {
            i1 = 0;
        }

        for (int j1 = 0; j1 < i1; j1++) {
            double d = startChunkX * 16 + this.random.nextInt(16);
            double d1 = this.random.nextInt(world.dimension.getHeight() - 32) + 8;
            double d2 = startChunkZ * 16 + this.random.nextInt(16);
            int i2 = 1;
            if (this.random.nextInt(8) == 0) {
                double d4 = d1 + this.random.nextInt(12) + 10.0;
                float f = this.random.nextFloat() * 3.141593F * 3.0F;
                float f1 = (this.random.nextFloat() - 0.5F) * 2.0F / 8.0F;
                float f2 = this.random.nextFloat() + 0.8F;
                this.generateCaveWaterfallNode(this.random.nextLong(), chunkX, chunkZ, blocks, d, d4, d2, f2, f, f1, 0, 0, 1.0, 2, d1);
                i2 += this.random.nextInt(4);
            }

            for (int i3 = 0; i3 < i2; i3++) {
                float f = this.random.nextFloat() * 3.141593F * 3.0F;
                float f1 = (this.random.nextFloat() - 0.5F) * 2.0F / 8.0F;
                float f2 = this.random.nextFloat() + 0.8F;
                this.generateCaveNode(this.random.nextLong(), startChunkX, startChunkZ, chunkX, chunkZ, blocks, d, d1, d2, f2, f, f1, 0, 0, 1.0, 0);
            }
        }
    }

    protected void generateCaveWaterfallNode(long seed, int chunkX, int chunkZ, int[] blocks, double x, double y, double z, float baseWidth, float yaw, float pitch, int tunnel, int tunnelCount, double widthHeightRatio, int state, double bd) {
        double sd = y;
        double d4 = chunkX * 16 + 8;
        double d5 = chunkZ * 16 + 8;
        float f3 = 0.0F;
        float f4 = 0.0F;
        Random random = new Random(seed);

        do {
            if (y != sd && state == 2) {
                state = 1;
            }

            double d6 = 1.5 + MathHelper.sin(tunnel * 3.141593F / tunnelCount) * baseWidth * 1.5F;
            double d7 = d6 * widthHeightRatio;
            float f5 = MathHelper.cos(pitch);
            float f6 = MathHelper.sin(pitch);
            if (Math.abs(y - bd) < 2.0) {
                y -= 2.0;
            } else {
                y -= random.nextDouble() + 1.0;
            }

            pitch *= 0.7F;
            pitch += f4 * 0.1F;
            yaw += f3 * 0.1F;
            f4 *= 0.9F;
            f3 *= 0.75F;
            f4 += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0F;
            f3 += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0F;
            double d8a = x - d4;
            double d9a = z - d5;
            double d10a = tunnelCount - tunnel;
            double d11 = baseWidth + 2.0F + 16.0F;
            if (d8a * d8a + d9a * d9a - d10a * d10a > d11 * d11) {
                return;
            }

            if (x < d4 - 16.0 - d6 * 2.0 || z < d5 - 16.0 - d6 * 2.0 || x > d4 + 16.0 + d6 * 2.0 || z > d5 + 16.0 + d6 * 2.0) {
                return;
            }

            int d8 = MathHelper.floor(x - d6) - chunkX * 16 - 1;
            int l1 = MathHelper.floor(x + d6) - chunkX * 16 + 1;
            int d9 = MathHelper.floor(y - d7) - 1;
            int i2 = MathHelper.floor(y + d7) + 1;
            int d10 = MathHelper.floor(z - d6) - chunkZ * 16 - 1;
            int j2 = MathHelper.floor(z + d6) - chunkZ * 16 + 1;
            if (d8 < 0) {
                d8 = 0;
            }

            if (l1 > 16) {
                l1 = 16;
            }

            if (d9 < 1) {
                d9 = 1;
            }

            if (i2 > 119) {
                i2 = 119;
            }

            if (d10 < 0) {
                d10 = 0;
            }

            if (j2 > 16) {
                j2 = 16;
            }

            boolean flag2 = false;

            for (int k2 = d8; !flag2 && k2 < l1; k2++) {
                for (int i3 = d10; !flag2 && i3 < j2; i3++) {
                    for (int j3 = i2 + 1; !flag2 && j3 >= d9 - 1; j3--) {
                        int k3 = (k2 * 16 + i3) * world.dimension.getHeight() + j3;
                        if (j3 >= 0 && j3 < world.dimension.getHeight()) {
                            if (blocks[k3] == Block.FLOWING_WATER.id || blocks[k3] == Block.WATER.id) {
                                flag2 = true;
                            }

                            if ((j3 == i2 + 1 || j3 == i2) && state == 2) {
                                this.possibleTopWater.add(new int[]{k2 + chunkX * 16, j3, i3 + chunkZ * 16});
                            }

                            if (j3 != d9 - 1 && k2 != d8 && k2 != l1 - 1 && i3 != d10 && i3 != j2 - 1) {
                                j3 = d9;
                            }
                        }
                    }
                }
            }

            for (int l2 = d8; l2 < l1; l2++) {
                double d12 = (l2 + chunkX * 16 + 0.5 - x) / d6;

                for (int l3 = d10; l3 < j2; l3++) {
                    double d13 = (l3 + chunkZ * 16 + 0.5 - z) / d6;
                    int i4 = (l2 * 16 + l3) * world.dimension.getHeight() + i2;
                    boolean flag3 = false;
                    if (!(d12 * d12 + d13 * d13 >= 1.0)) {
                        for (int j4 = i2 - 1; j4 >= d9; j4--) {
                            double d14 = (j4 + 0.5 - y) / d7;
                            if (d14 > -0.7 && d12 * d12 + d14 * d14 + d13 * d13 < 1.0) {
                                int currentBlock = blocks[i4];
                                if (currentBlock == Block.GRASS.id) {
                                    flag3 = true;
                                }

                                if (currentBlock == Block.STONE.id || currentBlock == Block.DIRT.id || currentBlock == Block.GRASS.id) {
                                    blocks[i4] = 0;
                                    if (flag3 && blocks[i4 - 1] == Block.DIRT.id) {
                                        blocks[i4 - 1] = ((TropicraftBiome)this.world.dimension.biomeSource.getBiome(l2 + chunkX * 16, l3 + chunkZ * 16)).surfaceBlock.id;
                                    }
                                }
                            }

                            i4--;
                        }
                    }
                }
            }
        } while (sd - y < 2.0);
    }

    protected void generateCaveNode(
            long seed,
            int lx,
            int lz,
            int i,
            int j,
            int[] blocks,
            double d,
            double d1,
            double d2,
            float f,
            float f1,
            float f2,
            int k,
            int i1,
            double d3,
            int generation
    ) {
        if (generation <= 5) {
            double d4 = i * 16 + 8;
            double d5 = j * 16 + 8;
            float f3 = 0.0F;
            float f4 = 0.0F;
            Random random = new Random(seed);
            if (i1 <= 0) {
                i1 = this.random.nextInt(70) + 60;
            }

            boolean flag = false;
            if (k == -1) {
                k = i1 / 2;
                flag = true;
            }

            int k1 = random.nextInt(i1 / 2) + i1 / 6;
            boolean flag1 = random.nextInt(6) == 0;

            while (k < i1) {
                double d6 = 1.5 + MathHelper.sin(k * 3.141593F / i1) * f * 1.0F;
                double d7 = d6 * d3;
                float f5 = MathHelper.cos(f2);
                float f6 = MathHelper.sin(f2);
                d += MathHelper.cos(f1) * f5;
                d1 += f6;
                d2 += MathHelper.sin(f1) * f5;
                if (flag1) {
                    f2 *= 0.92F;
                } else {
                    f2 *= 0.7F;
                }

                f2 += f4 * 0.1F;
                f1 += f3 * 0.1F;
                f4 *= 0.9F;
                f3 *= 0.75F;
                f4 += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0F;
                f3 += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0F;
                if (!flag && k == k1 && f > 0.8F && i1 > 0 && generation < 5) {
                    this.generateCaveNode(
                            random.nextLong(), lx, lz, i, j, blocks, d, d1, d2, random.nextFloat() * 0.5F + 0.5F, f1 - 1.570796F, f2 / 3.0F, k, i1, 1.0, generation + 1
                    );
                    this.generateCaveNode(
                            random.nextLong(), lx, lz, i, j, blocks, d, d1, d2, random.nextFloat() * 0.5F + 0.5F, f1 + 1.570796F, f2 / 3.0F, k, i1, 1.0, generation + 1
                    );
                    if (random.nextBoolean()) {
                        int sign = random.nextBoolean() ? 1 : -1;
                        this.generateCaveNode(
                                random.nextLong(),
                                lx,
                                lz,
                                i,
                                j,
                                blocks,
                                d,
                                d1,
                                d2,
                                random.nextFloat() * 0.5F + 0.5F,
                                f1 - 4.770796F * sign,
                                f2 / 3.0F,
                                k,
                                i1,
                                1.0,
                                generation + 1
                        );
                        if (random.nextBoolean()) {
                            this.generateCaveNode(
                                    random.nextLong(),
                                    lx,
                                    lz,
                                    i,
                                    j,
                                    blocks,
                                    d,
                                    d1,
                                    d2,
                                    random.nextFloat() * 0.5F + 0.5F,
                                    f1 + 4.770796F * sign,
                                    f2 / 3.0F,
                                    k,
                                    i1,
                                    1.0,
                                    generation + 1
                            );
                        }
                    }

                    return;
                }

                if (flag || random.nextInt(8) != 0) {
                    double d8a = d - d4;
                    double d9a = d2 - d5;
                    double d10a = i1 - k;
                    double d11 = f + 2.0F + 16.0F;
                    if (d8a * d8a + d9a * d9a - d10a * d10a > d11 * d11) {
                        return;
                    }

                    if (!(d < d4 - 16.0 - d6 * 2.0) && !(d2 < d5 - 16.0 - d6 * 2.0) && !(d > d4 + 16.0 + d6 * 2.0) && !(d2 > d5 + 16.0 + d6 * 2.0)) {
                        int d8 = MathHelper.floor(d - d6) - i * 16 - 1;
                        int l1 = MathHelper.floor(d + d6) - i * 16 + 1;
                        int d9 = MathHelper.floor(d1 - d7) - 1;
                        int i2 = MathHelper.floor(d1 + d7) + 1;
                        int d10 = MathHelper.floor(d2 - d6) - j * 16 - 1;
                        int j2 = MathHelper.floor(d2 + d6) - j * 16 + 1;
                        if (d8 < 0) {
                            d8 = 0;
                        }

                        if (l1 > 16) {
                            l1 = 16;
                        }

                        if (d9 < 1) {
                            d9 = 1;
                        }

                        if (i2 > 120) {
                            i2 = 120;
                        }

                        if (d10 < 0) {
                            d10 = 0;
                        }

                        if (j2 > 16) {
                            j2 = 16;
                        }

                        boolean flag2 = false;

                        for (int k2 = d8; !flag2 && k2 < l1; k2++) {
                            for (int i3 = d10; !flag2 && i3 < j2; i3++) {
                                for (int j3 = i2 + 1; !flag2 && j3 >= d9 - 1; j3--) {
                                    int k3 = (k2 * 16 + i3) * world.dimension.getHeight() + j3;
                                    if (j3 >= 0 && j3 < world.dimension.getHeight()) {
                                        if ((blocks[k3] == Block.FLOWING_WATER.id || blocks[k3] == Block.WATER.id) && j3 > 34) {
                                            flag2 = true;
                                        }

                                        if (j3 != d9 - 1 && k2 != d8 && k2 != l1 - 1 && i3 != d10 && i3 != j2 - 1) {
                                            j3 = d9;
                                        }
                                    }
                                }
                            }
                        }

                        if (!flag2) {
                            for (int l2 = d8; l2 < l1; l2++) {
                                double d12 = (l2 + i * 16 + 0.5 - d) / d6;

                                for (int l3 = d10; l3 < j2; l3++) {
                                    double d13 = (l3 + j * 16 + 0.5 - d2) / d6;
                                    int i4 = (l2 * 16 + l3) * world.dimension.getHeight() + i2;
                                    boolean flag3 = false;
                                    if (!(d12 * d12 + d13 * d13 >= 1.0)) {
                                        for (int j4 = i2 - 1; j4 >= d9; j4--) {
                                            double d14 = (j4 + 0.5 - d1) / d7;
                                            if (d14 > -0.7 && d12 * d12 + d14 * d14 + d13 * d13 < 1.0) {
                                                int currentBlock = blocks[i4];
                                                if (currentBlock == Block.GRASS.id) {
                                                    flag3 = true;
                                                }

                                                if (currentBlock == Block.STONE.id || currentBlock == Block.DIRT.id || currentBlock == Block.GRASS.id) {
                                                    if (j4 < 10) {
                                                        blocks[i4] = Block.FLOWING_LAVA.id;
                                                    } else {
                                                        blocks[i4] = 0;
                                                        if (flag3 && blocks[i4 - 1] == Block.DIRT.id) {
                                                            blocks[i4 - 1] = ((TropicraftBiome)this.world.dimension.biomeSource.getBiome(l2 + i * 16, l3 + j * 16)).surfaceBlock.id;
                                                        }
                                                    }
                                                }
                                            }

                                            i4--;
                                        }
                                    }
                                }
                            }

                            if (flag) {
                                break;
                            }
                        }
                    }
                }

                k++;
            }
        }
    }

    public void generateWater(World world, int i, int k) {
        int n = 0;

        for (int[] topWater : this.possibleTopWater) {
            if (topWater[0] >= i
                        && topWater[0] < i + 16
                        && topWater[2] >= k
                        && topWater[2] < k + 16
                        && world.getBlockId(topWater[0], topWater[1] + 1, topWater[2]) == 1
                        && world.getBlockId(topWater[0], topWater[1], topWater[2]) == 0) {
                world.setBlock(topWater[0], topWater[1] + 1, topWater[2], Block.WATER.id);
                if (++n > 4) {
                    break;
                }
            }
        }
    }
}
