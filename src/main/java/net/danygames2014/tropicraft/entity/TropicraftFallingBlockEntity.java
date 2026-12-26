package net.danygames2014.tropicraft.entity;

import net.danygames2014.tropicraft.Tropicraft;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.SandBlock;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.server.entity.EntitySpawnDataProvider;
import net.modificationstation.stationapi.api.server.entity.HasTrackingParameters;
import net.modificationstation.stationapi.api.util.Identifier;
import net.modificationstation.stationapi.api.util.TriState;

@HasTrackingParameters(updatePeriod = Integer.MAX_VALUE, sendVelocity = TriState.FALSE, trackingDistance = 64)
public class TropicraftFallingBlockEntity extends Entity implements EntitySpawnDataProvider {
    public int blockId;
    public int timeFalling = 0;
    
    public TropicraftFallingBlockEntity(World world) {
        super(world);
        this.dataTracker.startTracking(10, 0);
        this.blockId = 0;
        this.blocksSameBlockSpawning = true;
        this.setBoundingBoxSpacing(0.98F, 0.98F);
        this.standingEyeHeight = this.height / 2.0F;
        this.velocityX = 0.0F;
        this.velocityY = 0.0F;
        this.velocityZ = 0.0F;
        this.prevX = x;
        this.prevY = y;
        this.prevZ = z;
    }

    public TropicraftFallingBlockEntity(World world, double x, double y, double z) {
        this(world);
        this.setPosition(x, y, z);
    }
    
    public TropicraftFallingBlockEntity(World world, double x, double y, double z, int blockId) {
        this(world, x, y, z);
        this.blockId = blockId;
        this.dataTracker.set(10, this.blockId);
    }

    @Override
    protected void initDataTracker() {

    }
    
    // Logic
    public void tick() {
        if (this.blockId == 0) {
            this.blockId = dataTracker.getInt(10);
        }
        
        this.prevX = this.x;
        this.prevY = this.y;
        this.prevZ = this.z;
        this.timeFalling++;
        this.velocityY -= 0.04F;
        this.move(this.velocityX, this.velocityY, this.velocityZ);
        this.velocityX *= 0.98F;
        this.velocityY *= 0.98F;
        this.velocityZ *= 0.98F;
        int blockX = MathHelper.floor(this.x);
        int blockY = MathHelper.floor(this.y);
        int blockZ = MathHelper.floor(this.z);
        
        if (this.world.getBlockId(blockX, blockY, blockZ) == this.blockId) {
            this.world.setBlock(blockX, blockY, blockZ, 0);
        }

        if (this.onGround) {
            this.velocityX *= 0.7F;
            this.velocityZ *= 0.7F;
            this.velocityY *= -0.5F;
            this.markDead();
            if ((!this.world.canPlace(this.blockId, blockX, blockY, blockZ, true, 1) || SandBlock.canFallThrough(this.world, blockX, blockY - 1, blockZ) || !this.world.setBlock(blockX, blockY, blockZ, this.blockId)) && !this.world.isRemote) {
                this.dropItem(this.blockId, 1);
            }
        } else if (this.timeFalling > 100 && !this.world.isRemote) {
            this.dropItem(this.blockId, 1);
            this.markDead();
        }

    }

    public boolean isCollidable() {
        return !this.dead;
    }
    
    protected boolean bypassesSteppingEffects() {
        return false;
    }

    // Rendering
    @Environment(EnvType.CLIENT)
    public float getShadowRadius() {
        return 0.0F;
    }

    @Environment(EnvType.CLIENT)
    public World getWorld() {
        return this.world;
    }
    
    // NBT
    protected void writeNbt(NbtCompound nbt) {
        nbt.putInt("Tile", this.blockId);
    }

    protected void readNbt(NbtCompound nbt) {
        this.blockId = nbt.getInt("Tile");
    }

    // EntitySpawnDataProvider
    @Override
    public Identifier getHandlerIdentifier() {
        return Tropicraft.NAMESPACE.id("falling_block");
    }

    @Override
    public boolean syncTrackerAtSpawn() {
        return true;
    }
}
