package com.josebieco.dirtcheapgolems;

import com.josebieco.dirtcheapgolems.config.GolemConfig;
import com.josebieco.dirtcheapgolems.gametest.ModGameTests;
import com.josebieco.dirtcheapgolems.platform.Services;
import com.josebieco.dirtcheapgolems.registry.ModDataComponents;
import com.josebieco.dirtcheapgolems.registry.ModEffects;
import com.josebieco.dirtcheapgolems.registry.ModEntities;
import com.josebieco.dirtcheapgolems.registry.ModItems;
import net.minecraft.resources.Identifier;

/** Loader-independent entry point: every loader module calls {@link #init()} first. */
public final class DirtCheapGolems {
    public static final String MOD_ID = "dirtcheapgolems";
    /** System property set by every Gradle dev run; absent in a released game. */
    public static final String GAMETESTS_PROPERTY = "dirtcheapgolems.gametests";

    private DirtCheapGolems() {}

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static void init() {
        GolemConfig.SPEC.load(Services.PLATFORM.configDir().resolve(MOD_ID + "-common.toml"));
        // Class loading registers the entries; entities first, items reference them (Fabric registers immediately).
        ModEntities.init();
        ModDataComponents.init();
        ModItems.init();
        ModEffects.init();
        // GameTest functions exist only in dev runs (every Gradle run sets this property);
        // players' games never see them in /test.
        if (Boolean.getBoolean(GAMETESTS_PROPERTY)) ModGameTests.register();
    }
}
