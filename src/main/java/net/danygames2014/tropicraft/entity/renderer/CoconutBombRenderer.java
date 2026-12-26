package net.danygames2014.tropicraft.entity.renderer;

import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;

public class CoconutBombRenderer extends EntityRenderer {

    @Override
    public void render(Entity entity, double x, double y, double z, float yaw, float pitch) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)x, (float)y, (float)z);
        GL11.glEnable(32826);
        GL11.glScalef(0.5F, 0.5F, 0.5F);
        this.bindTexture("/assets/tropicraft/stationapi/textures/item/coconut_bomb.png");
        Tessellator tessellator = Tessellator.INSTANCE;
        GL11.glRotatef(180.0F - this.dispatcher.yaw, 0.0F, 1.0F, 0.0F);
        GL11.glRotatef(-this.dispatcher.pitch, 1.0F, 0.0F, 0.0F);
        tessellator.startQuads();
        tessellator.normal(0.0F, 1.0F, 0.0F);
        tessellator.vertex(-0.5f, -0.25f, 0.0F, 0.0f, 1.0f);
        tessellator.vertex(0.5f, -0.25f, 0.0F, 1.0f, 1.0f);
        tessellator.vertex(0.5f, 0.75f, 0.0F, 1.0f, 0.0f);
        tessellator.vertex(-0.5f, 0.75f, 0.0F, 0.0f, 0.0f);
        tessellator.draw();
        GL11.glDisable(32826);
        GL11.glPopMatrix();
    }
}
