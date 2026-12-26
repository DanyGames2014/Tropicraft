package net.danygames2014.tropicraft.item.mask;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.entity.LostMaskEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.client.item.ArmorTextureProvider;
import net.modificationstation.stationapi.api.template.item.TemplateArmorItem;
import net.modificationstation.stationapi.api.util.Identifier;

public class MaskItem extends TemplateArmorItem implements ArmorTextureProvider {
    public static Object2ObjectOpenHashMap<Mask, Item> ALL_MASK_ITEMS = new Object2ObjectOpenHashMap<>();

    public final Mask mask;
    public MaskItem(Identifier identifier, Mask mask) {
        super(identifier, 2, 0, 0);
        this.mask = mask;

        if(ALL_MASK_ITEMS.containsKey(mask)) {
            throw new RuntimeException("Duplicate maskitem " + identifier + ", " + mask.identifier() + "already has an associated mask item");
        }

        ALL_MASK_ITEMS.put(mask, this);
    }

    @Override
    public Identifier getTexture(ArmorItem armor) {
        return Tropicraft.NAMESPACE.id("mask");
    }

    @Override
    public boolean useOnBlock(ItemStack stack, PlayerEntity user, World world, int x, int y, int z, int side) {
        int direction;
        switch (side) {
            case 0:
            case 1:
                return false;
            case 3:
                direction = 2;
                break;
            case 4:
                direction = 1;
                break;
            case 5:
                direction = 3;
                break;
            case 2:
            default:
                direction = 0;
                break;
        }

        LostMaskEntity entityMask = new LostMaskEntity(world, x, y, z, direction, this.mask);

        if (entityMask.canStay()) {
            if (!world.isRemote) {
                world.spawnEntity(entityMask);
            }

            if (!entityMask.dead) {
                stack.count--;
            }
        }

        return true;
    }
}
