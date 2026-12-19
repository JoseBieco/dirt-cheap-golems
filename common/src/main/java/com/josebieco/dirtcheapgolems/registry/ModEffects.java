package com.josebieco.dirtcheapgolems.registry;

import com.josebieco.dirtcheapgolems.platform.Services;
import com.josebieco.dirtcheapgolems.effect.SandInEyesEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

import java.util.function.Supplier;

public final class ModEffects {
    public static final Supplier<MobEffect> SAND_IN_EYES = Services.PLATFORM.register(BuiltInRegistries.MOB_EFFECT, "sand_in_eyes", SandInEyesEffect::new);

    private ModEffects() {}

    public static Holder<MobEffect> sandInEyes() {
        return BuiltInRegistries.MOB_EFFECT.wrapAsHolder(SAND_IN_EYES.get());
    }

    /** Loads the class, which registers the entries. */
    public static void init() {}
}
