package net.danygames2014.tropicraft.item.mask;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.modificationstation.stationapi.api.util.Identifier;

public class MaskRegistry {
    public static final Object2ObjectOpenHashMap<Identifier, Mask> REGISTRY = new Object2ObjectOpenHashMap<>();

    public static Mask registerMask(Mask mask) {
        if(REGISTRY.containsKey(mask.identifier())) {
            throw new RuntimeException("Duplicate key " + mask.identifier().toString() + " when registering masks");
        }

        REGISTRY.put(mask.identifier(), mask);

        return mask;
    }

    public static Mask getMask(Identifier identifier) {
        if(!REGISTRY.containsKey(identifier)) {
            return null;
        }
        return REGISTRY.get(identifier);
    }
}
