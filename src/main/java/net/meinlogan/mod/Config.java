package net.meinlogan.mod;

import net.neoforged.neoforge.common.ModConfigSpec;

/** Server config: config/meinsmpmod-server.toml */
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.DoubleValue COOLDOWN_MULTIPLIER = BUILDER
            .comment("Multiplies every ability cooldown. 0.5 = twice as often.")
            .defineInRange("cooldownMultiplier", 1.0, 0.0, 10.0);

    public static final ModConfigSpec.DoubleValue DAMAGE_MULTIPLIER = BUILDER
            .comment("Multiplies ability damage.")
            .defineInRange("damageMultiplier", 1.0, 0.0, 10.0);

    static final ModConfigSpec SPEC = BUILDER.build();
}
