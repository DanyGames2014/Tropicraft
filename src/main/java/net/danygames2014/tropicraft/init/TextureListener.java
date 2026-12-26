package net.danygames2014.tropicraft.init;

import net.danygames2014.tropicraft.item.mask.Mask;
import net.danygames2014.tropicraft.item.mask.MaskRegistry;
import net.danygames2014.tropicraft.Tropicraft;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.client.texture.atlas.ExpandableAtlas;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.util.Namespace;

public class TextureListener {
    @Entrypoint.Namespace
    public static Namespace NAMESPACE;
    
    public static int purifiedSand = 0;
    
    public static int tropicsWaterStill = 0;
    public static int tropicsWaterFlowing = 0;
    
    @EventListener
    public void registerTextures(TextureRegisterEvent event) {
        ExpandableAtlas atlas = Atlases.getTerrain();
        
        purifiedSand = atlas.addTexture(NAMESPACE.id("block/purified_sand")).index;
        Tropicraft.purifiedSand.textureId = purifiedSand;
        
        tropicsWaterStill = atlas.addTexture(NAMESPACE.id("block/fluid/tropics_water_still")).index;
        tropicsWaterFlowing = atlas.addTexture(NAMESPACE.id("block/fluid/tropics_water_flowing")).index;

        for(Mask mask : MaskRegistry.REGISTRY.values()) {
            Atlases.getGuiItems().addTexture(mask.maskFront());
            Atlases.getGuiItems().addTexture(mask.maskBack());
        }
    }
}
