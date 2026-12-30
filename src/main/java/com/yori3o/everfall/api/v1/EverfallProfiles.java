package com.yori3o.everfall.api.v1;

import com.yori3o.everfall.mc.ParticleProfileRegistry;
import com.yori3o.everfall.mc.ProfileOverrides;
import java.util.List;

/** Client-thread API. Use after client resource loading, e.g. when opening a screen. */
public final class EverfallProfiles {
    private EverfallProfiles() {}

    /** Current selectable IDs including packs and config profiles. */
    public static List<String> ids() {
        return ParticleProfileRegistry.ids();
    }

    /** The effective profile, including temporary overrides. */
    public static String current() {
        return ProfileOverrides.profile().id();
    }

    /** Pushes a temporary profile with its defaults. Close on screen removal.
     * The last open override wins. No user preferences are written.
     * @throws IllegalArgumentException if the profile is unavailable
     */
    public static AutoCloseable override(String id) {
        return ProfileOverrides.push(id);
    }
}
