package net.danygames2014.tropicraft.mixin;

import net.danygames2014.tropicraft.entity.renderer.MaskRenderer;
import net.danygames2014.tropicraft.item.mask.MaskItem;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.client.StationRenderAPI;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public class PlayerEntityRendererMixin {
    @Shadow
    private BipedEntityModel bipedModel;

    @Inject(method = "renderMore(Lnet/minecraft/entity/player/PlayerEntity;F)V", at = @At("HEAD"))
    public void renderTropicraftFace(PlayerEntity playerEntity, float f, CallbackInfo ci) {
        ItemStack helmet = playerEntity.inventory.getArmorStack(3);
        if(helmet != null && helmet.getItem() instanceof MaskItem maskItem) {
            GL11.glPushMatrix();
            this.bipedModel.head.transform(0.0625F);

            float zOffset = playerEntity.isSneaking() ? -0.5F : -0.3F;
            StationRenderAPI.getBakedModelManager().getAtlas(Atlases.GAME_ATLAS_TEXTURE).bindTexture();

            GL11.glTranslatef(0.025F, 0.1125F, zOffset);
            GL11.glRotatef(180.0F, 1.0F, 0.0F, 0.0F);
            GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);

            MaskRenderer.renderMask(maskItem.mask);

            GL11.glPopMatrix();
        }
    }
}
