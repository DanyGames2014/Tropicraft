package net.danygames2014.tropicraft.item.mask;

public record MaskShape(
        int widthPixels,
        int heightPixels
) {
    public static final MaskShape W1H2 = new MaskShape(16, 32);
    public static final MaskShape W1H1 = new MaskShape(16, 16);
    public static final MaskShape W2H1 = new MaskShape(32, 16);
    public static final MaskShape W2H2 = new MaskShape(32, 32);
}
