package net.danygames2014.tropicraft.entity.renderer;

import net.danygames2014.tropicraft.entity.LostMaskEntity;
import net.danygames2014.tropicraft.item.mask.Mask;
import net.modificationstation.stationapi.api.client.StationRenderAPI;
import net.modificationstation.stationapi.api.client.texture.NativeImage;
import net.modificationstation.stationapi.api.client.texture.Sprite;
import net.modificationstation.stationapi.api.client.texture.SpriteContents;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.template.entityrenderer.TemplateEntityRenderer;
import net.modificationstation.stationapi.api.util.Identifier;
import org.lwjgl.opengl.GL11;

import java.util.HashMap;
import java.util.Map;

public class LostMaskRenderer extends TemplateEntityRenderer<LostMaskEntity> {
    private static final Map<Identifier, float[]> OFFSET_CACHE = new HashMap<>();

    @Override
    public void renderEntity(LostMaskEntity entity, double x, double y, double z, float yaw, float tickDelta) {
        StationRenderAPI.getBakedModelManager().getAtlas(Atlases.GAME_ATLAS_TEXTURE).bindTexture();
        GL11.glPushMatrix();
        GL11.glTranslated(x, y, z);
        GL11.glRotatef(yaw, 0.0F, 1.0F, 0.0F);

        float brightness = entity.getBrightnessAtEyes(tickDelta);

        GL11.glColor3f(brightness, brightness, brightness);

        Mask mask = entity.getMask();
        if (entity.mode == 1) {
            GL11.glRotatef(180.0F, 1.0F, 0.0F, 0.0F);
            float[] offsets = OFFSET_CACHE.computeIfAbsent(mask.identifier(), id -> getWallOffsets(mask.getFrontSprite()));
            MaskRenderer.renderWallMask(mask, 1.7F, 0.03125F, offsets[0], offsets[1]);
        } else {
            if (entity.onGround && !entity.isSubmergedInWater()) {
                GL11.glRotatef(entity.rotatorX, 1.0F, 0.0F, 0.0F);
                GL11.glRotatef(entity.rotatorY, 0.0F, 1.0F, 0.0F);
                GL11.glRotatef(entity.rotatorZ, 0.0F, 0.0F, 1.0F);
            }
            MaskRenderer.renderMask(mask);
        }

        GL11.glPopMatrix();
    }

    private static float[] getWallOffsets(Sprite sprite) {
        SpriteContents contents = sprite.getContents();
        NativeImage image = contents.getBaseFrame();
        int w = contents.getWidth();
        int h = contents.getHeight();
        int minX = w, minY = h, maxX = -1, maxY = -1;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                if ((image.getColor(x, y) & 0xFF) != 0) {
                    if (x < minX) minX = x;
                    if (y < minY) minY = y;
                    if (x > maxX) maxX = x;
                    if (y > maxY) maxY = y;
                }
            }
        }

        if (maxX < minX) return new float[]{0.0F, 0.0F};
        float centerU = (minX + maxX + 1) * 0.5F / w;
        float centerV = (minY + maxY + 1) * 0.5F / h;
        return new float[]{-(0.5F - centerU), -(0.5F - centerV)};
    }

    @Override
    public void postRenderEntity(LostMaskEntity entity, double dx, double dy, double dz, float yaw, float tickDelta) {
    }
}
