package net.danygames2014.tropicraft.item.mask;

import net.modificationstation.stationapi.api.client.texture.Sprite;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.util.Identifier;

public record Mask (Identifier identifier, Identifier maskFront, Identifier maskBack){
    private Sprite getSprite(Identifier identifier) {
        return Atlases.getGuiItems().getTexture(identifier).getSprite();
    }

    public Sprite getFrontSprite() {
        return getSprite(maskFront);
    }

    public Sprite getBackSprite() {
        return getSprite(maskFront);
    }
}
