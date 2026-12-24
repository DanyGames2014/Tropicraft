package net.danygames2014.tropicraft.entity.renderer;

import net.danygames2014.tropicraft.entity.LavaBallEntity;
import net.danygames2014.tropicraft.entity.model.LavaBallModel;
import net.modificationstation.stationapi.api.template.entityrenderer.TemplateEntityRenderer;
import org.lwjgl.opengl.GL11;

public class LavaBallRenderer extends TemplateEntityRenderer<LavaBallEntity> {

    protected LavaBallModel ball;

    public LavaBallRenderer() {
        this.shadowRadius = 0.5F;
        this.ball = new LavaBallModel();
    }

    @Override
    public void renderEntity(LavaBallEntity lavaBall, double x, double y, double z, float yaw, float tickDelta) {
        GL11.glPushMatrix();
        GL11.glTranslated(x, y - 0.5D, z);
        GL11.glScalef(lavaBall.size, lavaBall.size, lavaBall.size);
        this.bindTexture("/assets/tropicraft/stationapi/textures/entity/lava_ball.png");
        GL11.glColor3f(1.0F, 1.0F, tickDelta);
        this.ball.render(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F);
        GL11.glPopMatrix();
    }

    @Override
    public void postRenderEntity(LavaBallEntity entity, double dx, double dy, double dz, float yaw, float tickDelta) {

    }
}
