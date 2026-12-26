package net.danygames2014.tropicraft.init;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.event.MaskRegisterEvent;
import net.danygames2014.tropicraft.item.mask.Mask;
import net.mine_diver.unsafeevents.listener.EventListener;

public class MaskListener {
    public static Mask squareZordMask;
    public static Mask hornMonkeyMask;
    public static Mask oblongatronMask;
    public static Mask headinatorMask;
    public static Mask squareHornMask;
    public static Mask screwAttackMask;
    public static Mask theBrainMask;
    public static Mask batBoyMask;
    public static Mask invaderMask;
    public static Mask mojoMask;
    public static Mask warthogMask;
    public static Mask theHeartMask;
    public static Mask enigmaMask;

    @EventListener
    public void registerMasks(MaskRegisterEvent event) {
        squareZordMask = registerMask(event, "square_zord");
        hornMonkeyMask = registerMask(event, "horn_monkey");
        oblongatronMask = registerMask(event, "oblongatron");
        headinatorMask = registerMask(event, "headinator");
        squareHornMask = registerMask(event, "square_horn");
        screwAttackMask = registerMask(event, "screw_attack");
        theBrainMask = registerMask(event, "the_brain");
        batBoyMask = registerMask(event, "bat_boy");
        invaderMask = registerMask(event, "invader");
        mojoMask = registerMask(event, "mojo");
        warthogMask = registerMask(event, "warthog");
        theHeartMask = registerMask(event, "the_heart");
        enigmaMask = registerMask(event, "enigma");
    }

    private static Mask registerMask(MaskRegisterEvent event, String name) {
        return event.registerMask(new Mask(
                Tropicraft.NAMESPACE.id(name),
                Tropicraft.NAMESPACE.id("item/mask/world/" + name + "_front"),
                Tropicraft.NAMESPACE.id("item/mask/world/" + name + "_back")
        ));
    }
}
