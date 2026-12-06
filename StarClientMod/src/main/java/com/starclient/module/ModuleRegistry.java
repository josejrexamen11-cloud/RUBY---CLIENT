package com.starclient.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleRegistry {
    private static final List<ClientModule> MODULES = new ArrayList<>();
    private static boolean registered;

    private ModuleRegistry() {}

    public static void registerDefaults() {
        if (registered) return;
        registered = true;
        MODULES.add(new ClientModule("FPS Boost", "Performance profile toggle"));
        MODULES.add(new ClientModule("CPS Counter", "Clicks-per-second HUD toggle"));
        MODULES.add(new ClientModule("Toggle Sprint", "Sprint assistance toggle"));
        MODULES.add(new ClientModule("Zoom", "Zoom module toggle"));
        MODULES.add(new ClientModule("Armor Status", "Armor HUD toggle"));
        MODULES.add(new ClientModule("Keystrokes", "Keyboard HUD toggle"));
        MODULES.add(new ClientModule("Coordinates", "Position HUD toggle"));
    }

    public static List<ClientModule> all() {
        return Collections.unmodifiableList(MODULES);
    }
}
