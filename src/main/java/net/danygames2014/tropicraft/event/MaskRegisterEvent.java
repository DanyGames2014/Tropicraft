package net.danygames2014.tropicraft.event;

import net.danygames2014.tropicraft.item.mask.Mask;
import net.danygames2014.tropicraft.item.mask.MaskRegistry;
import net.mine_diver.unsafeevents.Event;

public class MaskRegisterEvent extends Event {
    public Mask registerMask(Mask mask) {
        return MaskRegistry.registerMask(mask);
    }
}
