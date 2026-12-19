package com.josebieco.dirtcheapgolems.platform;

import java.util.ServiceLoader;

public final class Services {
    /** Each loader module ships META-INF/services/com.josebieco.dirtcheapgolems.platform.Platform. */
    public static final Platform PLATFORM = ServiceLoader.load(Platform.class, Platform.class.getClassLoader())
        .findFirst().orElseThrow(() -> new IllegalStateException("No Dirt Cheap Golems platform implementation found"));

    private Services() {}
}
