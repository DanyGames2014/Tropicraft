package net.danygames2014.tropicraft.entity.model;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.EntityModel;

public class LavaBallModel extends EntityModel {
    private final ModelPart shape1;
    private final ModelPart shape2;
    private final ModelPart shape3;
    private final ModelPart shape4;

    public LavaBallModel() {
        this.shape1 = new ModelPart(0, 0);
        this.shape1.addCuboid(-5.0F, -5.0F, -5.0F, 10, 10, 10);
        this.shape1.setPivot(0.0F, 17.0F, 0.0F);
        this.shape1.mirror = true;

        this.shape2 = new ModelPart(22, 11);
        this.shape2.addCuboid(-3.5F, -3.5F, -7.0F, 7, 7, 14);
        this.shape2.setPivot(0.0F, 17.0F, 0.0F);
        this.shape2.mirror = true;

        this.shape3 = new ModelPart(29, 4);
        this.shape3.addCuboid(-3.5F, -7.0F, -3.5F, 7, 14, 7);
        this.shape3.setPivot(0.0F, 17.0F, 0.0F);
        this.shape3.mirror = true;

        this.shape4 = new ModelPart(22, 18);
        this.shape4.addCuboid(-7.0F, -3.5F, -3.5F, 14, 7, 7);
        this.shape4.setPivot(0.0F, 17.0F, 0.0F);
        this.shape4.mirror = true;
    }

    @Override
    public void render(float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch, float scale) {
        this.setAngles(limbAngle, limbDistance, animationProgress, headYaw, headPitch, scale);
        this.shape1.render(scale);
        this.shape2.render(scale);
        this.shape3.render(scale);
        this.shape4.render(scale);
    }

    @Override
    public void setAngles(float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch, float scale) {
        float nextPitch = this.shape1.pitch + 0.05F;
        float nextYaw = this.shape1.yaw + 0.05F;
        float nextRoll = this.shape1.roll + 0.05F;

        setRotation(this.shape1, nextPitch, nextYaw, nextRoll);
        setRotation(this.shape2, nextPitch, nextYaw, nextRoll);
        setRotation(this.shape3, nextPitch, nextYaw, nextRoll);
        setRotation(this.shape4, nextPitch, nextYaw, nextRoll);
    }

    private void setRotation(ModelPart part, float pitch, float yaw, float roll) {
        part.pitch = pitch;
        part.yaw = yaw;
        part.roll = roll;
    }
}
