package net.danygames2014.tropicraft.init;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.event.MaskRegisterEvent;
import net.danygames2014.tropicraft.item.mask.Mask;
import net.danygames2014.tropicraft.item.mask.MaskShape;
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
        squareZordMask = registerMask(event, MaskShape.W1H2, "square_zord");
        hornMonkeyMask = registerMask(event, MaskShape.W1H1, "horn_monkey");
        oblongatronMask = registerMask(event, MaskShape.W2H1, "oblongatron");
        headinatorMask = registerMask(event, MaskShape.W1H2, "headinator");
        squareHornMask = registerMask(event, MaskShape.W1H1, "square_horn");
        screwAttackMask = registerMask(event, MaskShape.W2H2, "screw_attack");
        theBrainMask = registerMask(event, MaskShape.W1H1, "the_brain");
        batBoyMask = registerMask(event, MaskShape.W1H1, "bat_boy");
        invaderMask = registerMask(event, MaskShape.W1H1, "invader");
        mojoMask = registerMask(event, MaskShape.W1H1, "mojo");
        warthogMask = registerMask(event, MaskShape.W1H1, "warthog");
        theHeartMask = registerMask(event, MaskShape.W1H1, "the_heart");
        enigmaMask = registerMask(event, MaskShape.W1H2, "enigma");
    }

    private static Mask registerMask(MaskRegisterEvent event, MaskShape maskShape, String name) {
        return event.registerMask(new Mask(
                Tropicraft.NAMESPACE.id(name),
                maskShape,
                Tropicraft.NAMESPACE.id("item/mask/world/" + name + "_front"),
                Tropicraft.NAMESPACE.id("item/mask/world/" + name + "_back")
        ));
    }
}
