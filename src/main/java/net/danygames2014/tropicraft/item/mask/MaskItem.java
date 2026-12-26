package net.danygames2014.tropicraft.item.mask;

import net.danygames2014.tropicraft.Tropicraft;
import net.minecraft.item.ArmorItem;
import net.modificationstation.stationapi.api.client.item.ArmorTextureProvider;
import net.modificationstation.stationapi.api.template.item.TemplateArmorItem;
import net.modificationstation.stationapi.api.util.Identifier;

public class MaskItem extends TemplateArmorItem implements ArmorTextureProvider {
    public final Mask mask;
    public MaskItem(Identifier identifier, Mask mask) {
        super(identifier, 2, 0, 0);
        this.mask = mask;
    }

    @Override
    public Identifier getTexture(ArmorItem armor) {
        return Tropicraft.NAMESPACE.id("mask");
    }
}
