package net.danygames2014.tropicraft.entity.renderer;

import net.danygames2014.tropicraft.entity.TropicraftFallingBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public class TropicraftFallingBlockRenderer extends EntityRenderer {
    private final BlockRenderManager blockRenderManager = new BlockRenderManager();

    public TropicraftFallingBlockRenderer() {
        this.shadowRadius = 0.5F;
    }
    
    @Override
    public void render(Entity entity, double x, double y, double z, float yaw, float pitch) {
        if (!(entity instanceof TropicraftFallingBlockEntity fallingBlockEntity)) {
            return;
        }
        
        GL11.glPushMatrix();
        GL11.glTranslated(x, y, z);
        this.bindTexture("/terrain.png");
        Block block = Block.BLOCKS[fallingBlockEntity.blockId];
        World world = fallingBlockEntity.getWorld();
        GL11.glDisable(2896);
        this.blockRenderManager.renderFallingBlockEntity(block, world, MathHelper.floor(fallingBlockEntity.x), MathHelper.floor(fallingBlockEntity.y), MathHelper.floor(fallingBlockEntity.z));
        GL11.glEnable(2896);
        GL11.glPopMatrix();
    }
}
