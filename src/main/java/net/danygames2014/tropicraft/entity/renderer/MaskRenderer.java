package net.danygames2014.tropicraft.entity.renderer;

import net.danygames2014.tropicraft.item.mask.Mask;
import net.minecraft.client.render.Tessellator;
import net.modificationstation.stationapi.api.client.texture.Sprite;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

public class MaskRenderer {
    public static void renderMask(Mask mask) {
        GL11.glPushMatrix();
        Tessellator tessellator = Tessellator.INSTANCE;

        float offsetX = 0.0F;
        float offsetY = 0.3F;
        float scale = 1.7F;
        float thickness = 0.03125F;

        GL11.glEnable(GL12.GL_RESCALE_NORMAL);
        GL11.glTranslatef(-offsetX, -offsetY, 0.0F);
        GL11.glScalef(scale, scale, scale);
        GL11.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
        GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
        GL11.glTranslatef(-0.5F, -0.5F, 0.0F);

        tessellator.startQuads();
        extrudeSprite(tessellator, mask.getFrontSprite(), mask.getBackSprite(), thickness);
        tessellator.draw();

        GL11.glDisable(GL12.GL_RESCALE_NORMAL);
        GL11.glPopMatrix();
    }

    public static void renderWallMask(Mask mask, float scale, float thickness, float shiftX, float shiftY) {
        GL11.glPushMatrix();
        Tessellator tessellator = Tessellator.INSTANCE;

        GL11.glEnable(GL12.GL_RESCALE_NORMAL);
        GL11.glScalef(scale, scale, scale);
        GL11.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
        GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
        GL11.glTranslatef(-0.5F + shiftX, -0.5F + shiftY, thickness * 0.5F);

        tessellator.startQuads();
        extrudeSprite(tessellator, mask.getFrontSprite(), mask.getBackSprite(), thickness);
        tessellator.draw();

        GL11.glDisable(GL12.GL_RESCALE_NORMAL);
        GL11.glPopMatrix();
    }

    public static void extrudeSprite(Tessellator tessellator, Sprite frontSprite, Sprite backSprite, float thickness) {
        Sprite back = backSprite != null ? backSprite : frontSprite;

        float frontMinU = frontSprite.getMinU();
        float frontMaxU = frontSprite.getMaxU();
        float frontMinV = frontSprite.getMinV();
        float frontMaxV = frontSprite.getMaxV();

        float backMinU = back.getMinU();
        float backMaxU = back.getMaxU();
        float backMinV = back.getMinV();
        float backMaxV = back.getMaxV();

        int tileWidth = frontSprite.getContents().getWidth();
        int tileHeight = frontSprite.getContents().getHeight();
        int slicesX = Math.max(1, Math.min(tileWidth, 64));
        int slicesY = Math.max(1, Math.min(tileHeight, 64));

        float atlasWidth = tileWidth / (frontMaxU - frontMinU);
        float atlasHeight = tileHeight / (frontMaxV - frontMinV);

        float halfTexelU = 0.5F / atlasWidth;
        float halfTexelV = 0.5F / atlasHeight;

        float width = 1.0F;
        float height = 1.0F;

        // Front
        tessellator.normal(0.0F, 0.0F, -1.0F);
        tessellator.vertex(0.0, height, -thickness, frontMaxU, frontMinV);
        tessellator.vertex(width, height, -thickness, frontMinU, frontMinV);
        tessellator.vertex(width, 0.0, -thickness, frontMinU, frontMaxV);
        tessellator.vertex(0.0, 0.0, -thickness, frontMaxU, frontMaxV);

        // Back
        tessellator.normal(0.0F, 0.0F, 1.0F);
        tessellator.vertex(0.0, 0.0, 0.0, backMaxU, backMaxV);
        tessellator.vertex(width, 0.0, 0.0, backMinU, backMaxV);
        tessellator.vertex(width, height, 0.0, backMinU, backMinV);
        tessellator.vertex(0.0, height, 0.0, backMaxU, backMinV);

        // Left
        tessellator.normal(-1.0F, 0.0F, 0.0F);
        for (int slice = 0; slice < slicesX; slice++) {
            float progress = slice / (float) slicesX;
            float edgeU = frontMaxU + (frontMinU - frontMaxU) * progress - halfTexelU;
            float edgeX = width * progress;
            tessellator.vertex(edgeX, 0.0, -thickness, edgeU, frontMaxV);
            tessellator.vertex(edgeX, 0.0, 0.0, edgeU, frontMaxV);
            tessellator.vertex(edgeX, height, 0.0, edgeU, frontMinV);
            tessellator.vertex(edgeX, height, -thickness, edgeU, frontMinV);
        }

        // Right
        tessellator.normal(1.0F, 0.0F, 0.0F);
        for (int slice = 0; slice < slicesX; slice++) {
            float progress = slice / (float) slicesX;
            float edgeU = frontMaxU + (frontMinU - frontMaxU) * progress - halfTexelU;
            float edgeX = width * progress + thickness;
            tessellator.vertex(edgeX, height, -thickness, edgeU, frontMinV);
            tessellator.vertex(edgeX, height, 0.0, edgeU, frontMinV);
            tessellator.vertex(edgeX, 0.0, 0.0, edgeU, frontMaxV);
            tessellator.vertex(edgeX, 0.0, -thickness, edgeU, frontMaxV);
        }

        // Top
        tessellator.normal(0.0F, 1.0F, 0.0F);
        for (int slice = 0; slice < slicesY; slice++) {
            float progress = slice / (float) slicesY;
            float edgeV = frontMaxV + (frontMinV - frontMaxV) * progress - halfTexelV;
            float edgeY = height * progress + thickness;
            tessellator.vertex(0.0, edgeY, 0.0, frontMaxU, edgeV);
            tessellator.vertex(width, edgeY, 0.0, frontMinU, edgeV);
            tessellator.vertex(width, edgeY, -thickness, frontMinU, edgeV);
            tessellator.vertex(0.0, edgeY, -thickness, frontMaxU, edgeV);
        }

        // Bottom;
        tessellator.normal(0.0F, -1.0F, 0.0F);
        for (int slice = 0; slice < slicesY; slice++) {
            float progress = slice / (float) slicesY;
            float edgeV = frontMaxV + (frontMinV - frontMaxV) * progress - halfTexelV;
            float edgeY = height * progress;
            tessellator.vertex(width, edgeY, 0.0, frontMinU, edgeV);
            tessellator.vertex(0.0, edgeY, 0.0, frontMaxU, edgeV);
            tessellator.vertex(0.0, edgeY, -thickness, frontMaxU, edgeV);
            tessellator.vertex(width, edgeY, -thickness, frontMinU, edgeV);
        }
    }
}
