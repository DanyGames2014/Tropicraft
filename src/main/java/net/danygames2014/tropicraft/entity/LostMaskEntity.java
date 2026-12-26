package net.danygames2014.tropicraft.entity;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.init.MaskListener;
import net.danygames2014.tropicraft.item.mask.Mask;
import net.danygames2014.tropicraft.item.mask.MaskItem;
import net.danygames2014.tropicraft.item.mask.MaskRegistry;
import net.danygames2014.tropicraft.item.mask.MaskShape;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.server.entity.EntitySpawnDataProvider;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.List;

public class LostMaskEntity extends Entity implements EntitySpawnDataProvider {
    private int ticks;
    public int mode;
    public String name;
    public int direction;
    public int tileX;
    public int tileY;
    public int tileZ;
    public int rotatorX;
    public int rotatorY;
    public int rotatorZ;
    public Identifier mask;

    private int lerpSteps;
    private double lerpX;
    private double lerpY;
    private double lerpZ;
    private double lerpYaw;
    private double lerpPitch;

    public LostMaskEntity(World world) {
        super(world);
        this.blocksSameBlockSpawning = true;
        this.rotatorX = 0;
        this.rotatorY = 0;
        this.rotatorZ = 0;
        this.direction = 0;
        this.mode = 0;
        this.mask = MaskListener.squareHornMask.identifier();
        this.setBoundingBoxSpacing(1.0F, 0.25F);
        this.dataTracker.set(16, this.mask.toString());
        this.dataTracker.set(17, this.mode);
    }

    public LostMaskEntity(World world, double x, double y, double z) {
        this(world, x, y, z, MaskListener.squareHornMask);
    }

    public LostMaskEntity(World world, double x, double y, double z, Mask mask) {
        this(world);
        this.setPosition(x, y + (double) this.standingEyeHeight, z);
        this.velocityX = 0.0;
        this.velocityY = 0.0;
        this.velocityZ = 0.0;
        this.prevX = x;
        this.prevY = y;
        this.prevZ = z;
        this.mask = mask.identifier();
        this.mode = 0;
        this.setBoundingBoxSpacing(1.0F, 0.25F);
        this.dataTracker.set(16, this.mask.toString());
        this.dataTracker.set(17, this.mode);
    }

    public LostMaskEntity(World world, int tileX, int tileY, int tileZ, int direction, Mask mask) {
        this(world);
        this.tileX = tileX;
        this.tileY = tileY;
        this.tileZ = tileZ;
        this.mode = 1;
        this.mask = mask.identifier();
        this.setBoundingBoxSpacing(0.5F, 0.5F);
        this.wallRotation(direction);
        this.dataTracker.set(16, this.mask.toString());
        this.dataTracker.set(17, this.mode);
    }

    @Override
    protected boolean bypassesSteppingEffects() {
        return false;
    }

    @Override
    protected void initDataTracker() {
        this.dataTracker.startTracking(16, "");
        this.dataTracker.startTracking(17, this.mode);
    }

    @Override
    protected void readNbt(NbtCompound nbt) {
        this.mask = Identifier.of(nbt.getString("Mask"));
        this.mode = nbt.getShort("Mode");
        this.direction = nbt.getByte("Dir");
        this.tileX = nbt.getInt("TileX");
        this.tileY = nbt.getInt("TileY");
        this.tileZ = nbt.getInt("TileZ");
        this.dataTracker.set(16, this.mask.toString());
        this.dataTracker.set(17, this.mode);
        if (this.mode == 1) {
            this.setBoundingBoxSpacing(0.5F, 0.5F);
            this.wallRotation(this.direction);
        } else {
            this.setBoundingBoxSpacing(1.0F, 0.25F);
        }
    }

    @Override
    protected void writeNbt(NbtCompound nbt) {
        nbt.putString("Mask", this.mask.toString());
        nbt.putShort("Mode", (short) this.mode);
        nbt.putByte("Dir", (byte) this.direction);
        nbt.putInt("TileX", this.tileX);
        nbt.putInt("TileY", this.tileY);
        nbt.putInt("TileZ", this.tileZ);
    }

    @Override
    public Box getBoundingBox() {
        if(mode == 0) {
            return this.boundingBox;
        }
        return null;
    }

    @Override
    public boolean isCollidable() {
        return true;
    }

    @Override
    public boolean isPushable() {
        return this.mode == 0;
    }

    @Override
    public boolean damage(Entity damageSource, int amount) {
        if (!this.dead && !this.world.isRemote) {
            this.markDead();
            this.scheduleVelocityUpdate();
            Item item = MaskItem.ALL_MASK_ITEMS.get(getMask());
            if (item != null) {
                this.world.spawnEntity(new ItemEntity(
                        this.world,
                        this.x,
                        this.y,
                        this.z,
                        new ItemStack(item)
                ));
            }
        }
        return true;
    }

    public void setPositionAndAnglesInterpolated(double x, double y, double z, float yaw, float pitch, int steps) {
        this.lerpX = x;
        this.lerpY = y;
        this.lerpZ = z;
        this.lerpYaw = yaw;
        this.lerpPitch = pitch;
        this.lerpSteps = steps + 4;
    }

    @Override
    public void tick() {
        super.tick();
        this.mask = Identifier.of(this.dataTracker.getString(16));
        this.mode = this.dataTracker.getInt(17);

        if (this.mode == 0) {
            this.prevX = this.x;
            this.prevY = this.y;
            this.prevZ = this.z;

            int samples = 5;
            double submersion = 0.0;
            for (int i = 0; i < samples; i++) {
                double minY = this.boundingBox.minY + (this.boundingBox.maxY - this.boundingBox.minY) * i / samples - 0.125;
                double maxY = this.boundingBox.minY + (this.boundingBox.maxY - this.boundingBox.minY) * (i + 1) / samples - 0.125;
                Box slice = Box.create(this.boundingBox.minX, minY, this.boundingBox.minZ, this.boundingBox.maxX, maxY, this.boundingBox.maxZ);
                if (this.world.isMaterialInBox(slice, Material.WATER)) {
                    submersion += 1.0 / samples;
                }
            }

            if (this.world.isRemote) {
                if (this.lerpSteps > 0) {
                    double nx = this.x + (this.lerpX - this.x) / this.lerpSteps;
                    double ny = this.y + (this.lerpY - this.y) / this.lerpSteps;
                    double nz = this.z + (this.lerpZ - this.z) / this.lerpSteps;
                    double deltaYaw = this.lerpYaw - this.yaw;
                    while (deltaYaw < -180.0) deltaYaw += 360.0;
                    while (deltaYaw >= 180.0) deltaYaw -= 360.0;

                    this.yaw = (float) (this.yaw + deltaYaw / this.lerpSteps);
                    this.pitch = (float) (this.pitch + (this.lerpPitch - this.pitch) / this.lerpSteps);
                    this.lerpSteps--;
                    this.setPosition(nx, ny, nz);
                    this.setRotation(this.yaw, this.pitch);
                } else {
                    this.setPosition(this.x + this.velocityX, this.y + this.velocityY, this.z + this.velocityZ);
                    if (this.onGround) {
                        this.velocityX *= 0.85;
                        this.velocityY *= 0.85;
                        this.velocityZ *= 0.85;
                    }
                    this.velocityX *= 0.85;
                    this.velocityY *= 0.95;
                    this.velocityZ *= 0.85;
                }
                return;
            }

            if (submersion < 1.0) {
                double buoyancy = submersion * 2.0 - 1.0;
                this.velocityY += 0.04F * buoyancy;
            } else {
                if (this.velocityY < 0.0) {
                    this.velocityY /= 2.0;
                }
                this.velocityY += 0.007F;
            }

            double maxSpeed = 0.4;
            this.velocityX = net.danygames2014.tropicraft.util.MathHelper.clamp(this.velocityX, -maxSpeed, maxSpeed);
            this.velocityZ = net.danygames2014.tropicraft.util.MathHelper.clamp(this.velocityZ, -maxSpeed, maxSpeed);

            if (this.onGround) {
                this.velocityX *= 0.75;
                this.velocityY *= 0.75;
                this.velocityZ *= 0.75;
            }

            this.move(this.velocityX, this.velocityY, this.velocityZ);
            this.pitch = 0.0F;

            double targetYaw = this.yaw;
            double dx = this.prevX - this.x;
            double dz = this.prevZ - this.z;
            if (dx * dx + dz * dz > 0.001) {
                targetYaw = (float) (Math.atan2(dz, dx) * 180.0 / Math.PI);
            }

            double deltaYaw = targetYaw - this.yaw;
            while (deltaYaw >= 180.0) deltaYaw -= 360.0;
            while (deltaYaw < -180.0) deltaYaw += 360.0;
            deltaYaw = net.danygames2014.tropicraft.util.MathHelper.clamp(deltaYaw, -20.0, 20.0);

            this.yaw = (float) (this.yaw + deltaYaw);
            this.setRotation(this.yaw, this.pitch);

            List nearby = this.world.getEntities(this, this.boundingBox.expand(0.2F, 0.0, 0.2F));
            if (nearby != null && !nearby.isEmpty()) {
                for (Object o : nearby) {
                    Entity entity = (Entity) o;
                    if (entity != this.passenger && entity.isPushable()) {
                        entity.onCollision(this);
                    }
                }
            }

            for (int i = 0; i < 4; i++) {
                int sx = MathHelper.floor(this.x + (i % 2 - 0.5) * 0.8);
                int sy = MathHelper.floor(this.y);
                int sz = MathHelper.floor(this.z + ((double) i / 2 - 0.5) * 0.8);
                if (this.world.getBlockId(sx, sy, sz) == Block.SNOW.id) {
                    this.world.setBlock(sx, sy, sz, 0);
                }
            }

            if (this.passenger != null && this.passenger.dead) {
                this.passenger = null;
            }

            this.updateRotator();
        } else if (this.ticks++ == 100 && !this.world.isRemote && this.mode == 1) {
            this.ticks = 0;
            if (!this.canStay()) {
                this.markDead();

                Item item = MaskItem.ALL_MASK_ITEMS.get(getMask());
                if (item != null) {
                    this.world.spawnEntity(new ItemEntity(
                            this.world,
                            this.x,
                            this.y,
                            this.z,
                            new ItemStack(item)
                    ));
                }
            }
        }
    }

    public void setMaskHeading(double dx, double dy, double dz, float speed, float spread) {
        float length = MathHelper.sqrt(dx * dx + dy * dy + dz * dz);
        dx /= length;
        dy /= length;
        dz /= length;
        dx += this.random.nextGaussian() * 0.0075F * spread;
        dy += this.random.nextGaussian() * 0.0075F * spread;
        dz += this.random.nextGaussian() * 0.0075F * spread;
        dx *= speed;
        dy *= speed;
        dz *= speed;
        this.velocityX = dx;
        this.velocityY = dy;
        this.velocityZ = dz;
        float horiz = MathHelper.sqrt(dx * dx + dz * dz);
        this.prevYaw = this.yaw = (float) (Math.atan2(dx, dz) * 180.0 / Math.PI);
        this.prevPitch = this.pitch = (float) (Math.atan2(dy, horiz) * 180.0 / Math.PI);
    }

    public void updateRotator() {
        if (!this.onGround && !this.submergedInWater && this.mode == 0) {
            this.rotatorX += 10;
            this.rotatorY += 20;
            this.rotatorZ += 20;
        } else {
            this.rotatorX = 270;
            this.rotatorY = 0;
            this.rotatorZ = 0;
        }
    }

    public void wallRotation(int direction) {
        this.direction = direction;
        this.prevYaw = this.yaw = direction * 90;

        Mask maskData = MaskRegistry.getMask(this.mask);
        MaskShape shape = (maskData != null && maskData.maskShape() != null) ? maskData.maskShape() : MaskShape.W1H1;

        int widthPx = shape.widthPixels();
        int heightPx = shape.heightPixels();

        float halfW = widthPx;
        float halfH = heightPx;
        float halfD = widthPx;

        if (direction != 0 && direction != 2) {
            halfW = 0.5F;
        } else {
            halfD = 0.5F;
        }

        halfW /= 32.0F;
        halfH /= 32.0F;
        halfD /= 32.0F;

        float posX = this.tileX + 0.5F;
        float posY = this.tileY + 0.5F;
        float posZ = this.tileZ + 0.5F;
        float wallOffset = 0.51F;
        float hOffset = getAxisOffset(widthPx);

        if (direction == 0) posZ -= wallOffset;
        if (direction == 1) posX -= wallOffset;
        if (direction == 2) posZ += wallOffset;
        if (direction == 3) posX += wallOffset;

        if (direction == 0) posX -= hOffset;
        if (direction == 1) posZ += hOffset;
        if (direction == 2) posX += hOffset;
        if (direction == 3) posZ -= hOffset;

        posY += getAxisOffset(heightPx);

        this.setPosition(posX, posY, posZ);

        float pad = -0.00625F;
        this.boundingBox.set(
                posX - halfW - pad,
                posY - halfH - pad,
                posZ - halfD - pad,
                posX + halfW + pad,
                posY + halfH + pad,
                posZ + halfD + pad
        );
    }

    private float getAxisOffset(int pixels) {
        int blocks = Math.max(1, Math.round(pixels / 16.0F));
        return (blocks % 2 == 0) ? 0.5F : 0.0F;
    }

    public boolean canStay() {
        if (!this.world.getEntityCollisions(this, this.boundingBox).isEmpty()) {
            return false;
        }

        Mask maskData = MaskRegistry.getMask(this.mask);
        MaskShape shape = (maskData != null && maskData.maskShape() != null) ? maskData.maskShape() : MaskShape.W1H1;

        int blocksWide = Math.max(1, Math.round(shape.widthPixels() / 16.0F));
        int blocksHigh = Math.max(1, Math.round(shape.heightPixels() / 16.0F));

        double halfWidthBlocks = shape.widthPixels() / 32.0;
        double halfHeightBlocks = shape.heightPixels() / 32.0;

        int startX = this.tileX;
        int startZ = this.tileZ;
        if (this.direction == 0 || this.direction == 2) {
            startX = MathHelper.floor(this.x - halfWidthBlocks);
        }
        if (this.direction == 1 || this.direction == 3) {
            startZ = MathHelper.floor(this.z - halfWidthBlocks);
        }
        int startY = MathHelper.floor(this.y - halfHeightBlocks);

        for (int w = 0; w < blocksWide; w++) {
            for (int h = 0; h < blocksHigh; h++) {
                Material material = (this.direction != 0 && this.direction != 2) ? this.world.getMaterial(this.tileX, startY + h, startZ + w) : this.world.getMaterial(startX + w, startY + h, this.tileZ);
                if (!material.isSolid()) {
                    return false;
                }
            }
        }

        List entities = this.world.getEntities(this, this.boundingBox);
        for (int i = 0; i < entities.size(); i++) {
            if (entities.get(i) instanceof LostMaskEntity) {
                return false;
            }
        }
        return true;
    }

    public Mask getMask() {
        return MaskRegistry.getMask(mask);
    }

    @Override
    public Identifier getHandlerIdentifier() {
        return Tropicraft.NAMESPACE.id("lost_mask");
    }

    @Override
    public boolean syncTrackerAtSpawn() {
        return true;
    }
}
