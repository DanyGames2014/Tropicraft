package net.danygames2014.tropicraft.block.volcano;

import net.danygames2014.tropicraft.Config;

import java.util.Random;
import java.util.function.Supplier;

public enum VolcanoState {
    DORMANT(() -> Config.WorldgenConfig.volcano.dormantDuration),
    SMOKING(() -> Config.WorldgenConfig.volcano.smokingDuration),
    RISING(() -> 3000),
    ERUPTING(() -> Config.WorldgenConfig.volcano.eruptingDuration),
    RETREATING(() -> 600);

    private static final Random random = new Random();

    private final Supplier<Integer> duration;

    VolcanoState(Supplier<Integer> duration) {
        this.duration = duration;
    }

    public static int getTimeBefore(VolcanoState state) {
        return switch (state) {
            case DORMANT -> RETREATING.duration.get();
            case SMOKING -> DORMANT.getVariedDuration();
            case RISING -> SMOKING.getVariedDuration();
            case ERUPTING -> RISING.duration.get();
            case RETREATING -> ERUPTING.getVariedDuration();
        };
    }

    public int getVariedDuration() {
        if(Config.WorldgenConfig.volcano.durationVariance == 0.0F) {
            return this.duration.get();
        }
        return this.duration.get() + ((random.nextBoolean() ? -1 : 1) * (random.nextInt(0, (int) (this.duration.get() * Config.WorldgenConfig.volcano.durationVariance))));
    }
}
