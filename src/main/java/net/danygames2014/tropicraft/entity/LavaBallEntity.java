package net.danygames2014.tropicraft.entity;

import net.danygames2014.tropicraft.Tropicraft;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.BlockState;

public class LavaBallEntity extends Entity {
    public boolean setFire;
    public float size;
    public boolean held;
    public int lifeTimer;

    public double accelerationX;
    public double accelerationY;
    public double accelerationZ;

    public LavaBallEntity(World world) {
        super(world);
        this.setFire = false;
        this.held = false;
        this.size = 1;
        this.lifeTimer = 0;
    }

    public LavaBallEntity(World world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
        super(world);
        this.setFire = false;
        this.setPositionAndAngles(x, y, z, 0, 0);
        this.accelerationX = velocityX;
        this.accelerationY = velocityY;
        this.accelerationZ = velocityZ;
        this.size = 1;
        this.held = false;
        this.lifeTimer = 0;
    }

    public LavaBallEntity(World world, float startSize) {
        super(world);
        this.size = startSize;
        this.setFire = false;
        this.held = true;
        this.lifeTimer = 0;
    }

    @Override
    public void onPlayerInteraction(PlayerEntity player) {
        super.onPlayerInteraction(player);
    }


//    public void supahDrip() {
//        float x = (float) getX();
//        float y = (float) getY();
//        float z = (float) getZ();
//
//        if (level.isClientSide) {
//            level.addParticle(ParticleTypes.LAVA, x, y, z, this.getDeltaMovement().x, -1.5F, this.getDeltaMovement().z);
//        }
//    }


    @Override
    public void tick() {
        super.tick();

        // System.out.println("laba ball: " + posX + " " + posY + " " + posZ);

        if (lifeTimer < 500) {
            lifeTimer++;
        } else {
            this.markDead();
        }

        double motionX = this.velocityX;
        double motionY = this.velocityY;
        double motionZ = this.velocityZ;

        if (size < 1) {
            size += .025;
        }

        if (onGround) {
            motionZ *= .95;
            motionX *= .95;
        }

        motionY *= .99;

        if (!onGround) {
            motionY -=.05F;
            if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
                for (int i = 0; i < 5 + random.nextInt(3); i++){
//                    supahDrip();
                }
            }
        }

        if (horizontalCollision) {
            motionZ = 0;
            motionX = 0;
        }

        //TODO: Note below, these used to be tempLavaMoving - maybe they still need to be?
        int thisX = (int)Math.floor(x);
        int thisY = (int)Math.floor(y);
        int thisZ = (int)Math.floor(z);

        BlockPos posCurrent = new BlockPos(thisX, thisY, thisZ);
        BlockPos posBelow = posCurrent.down();
        BlockState stateBelow = world.getBlockState(posBelow);

        if ((!world.getBlockState(posBelow).isAir() || !world.getBlockState(posBelow).getMaterial().isReplaceable()) && stateBelow.getMaterial() != Material.LAVA && !held) {
            if (setFire) {
                world.setBlock(thisX, thisY, thisZ, Tropicraft.temporaryLavaBlock.getDefaultState(), 0);
                this.markDead();
            }

            if (!setFire) {
                if (world.getBlockState(posCurrent.west()).isAir() || world.getBlockState(posCurrent.west()).getMaterial().isReplaceable()) {
                    world.setBlock(posCurrent.west().x, posCurrent.west().y, posCurrent.west().z, Tropicraft.temporaryLavaBlock.getDefaultState(), 0);
                }

                if (world.getBlockState(posCurrent.east()).isAir() || world.getBlockState(posCurrent.east()).getMaterial().isReplaceable()) {
                    world.setBlock(posCurrent.east().x, posCurrent.east().y, posCurrent.east().z, Tropicraft.temporaryLavaBlock.getDefaultState(), 0);
                }

                if (world.getBlockState(posCurrent.south()).isAir() || world.getBlockState(posCurrent.south()).getMaterial().isReplaceable()) {
                    world.setBlock(posCurrent.south().x, posCurrent.south().y, posCurrent.south().z, Tropicraft.temporaryLavaBlock.getDefaultState(), 0);
                }

                if (world.getBlockState(posCurrent.north()).isAir() || world.getBlockState(posCurrent.north()).getMaterial().isReplaceable()) {
                    world.setBlock(posCurrent.north().x, posCurrent.north().y, posCurrent.north().z, Tropicraft.temporaryLavaBlock.getDefaultState(), 0);
                }

                world.setBlock(thisX, thisY, thisZ, Tropicraft.temporaryLavaBlock.getDefaultState(), 0);
                setFire = true;
            }
        }

//        Vec3 motion = new Vec3(motionX + this.accelerationX, motionY + this.accelerationY, motionZ + this.accelerationZ);
//        this.setDeltaMovement(motion);

        this.velocityX = motionX;
        this.velocityY = motionY;
        this.velocityZ = motionZ;

        this.move(motionX + this.accelerationX, motionY + this.accelerationY, motionZ + this.accelerationZ);
    }

    @Override
    public boolean isPushable() {
        return true;
    }

    @Override
    protected void initDataTracker() {

    }

    @Override
    protected void readNbt(NbtCompound nbt) {
        this.lifeTimer = nbt.getInt("lifeTimer");
    }

    @Override
    protected void writeNbt(NbtCompound nbt) {
        nbt.putInt("lifeTimer", this.lifeTimer);
    }
}
