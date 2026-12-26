package net.danygames2014.tropicraft.init;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.event.MaskRegisterEvent;
import net.danygames2014.tropicraft.item.mask.Mask;
import net.mine_diver.unsafeevents.listener.EventListener;

public class MaskListener {
    public static Mask squareZordMask;

    @EventListener
    public void registerMasks(MaskRegisterEvent event) {
        squareZordMask = event.registerMask(new Mask(Tropicraft.NAMESPACE.id("square_zord"), Tropicraft.NAMESPACE.id("item/mask/world/square_zord_front"), Tropicraft.NAMESPACE.id("item/mask/world/square_zord_back")));
    }
}
