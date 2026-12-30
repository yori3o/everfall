package com.yori3o.everfall.mc;

import com.yori3o.everfall.core.config.ModConfig;
import com.yori3o.everfall.core.profile.ParticleProfile;
import java.util.ArrayList;
import java.util.List;

/** A transient view of the config for the renderer. YACL always sees the real config. */
public final class ProfileOverrides {
    private static final List<ProfileOverrides> STACK = new ArrayList<>();
    private final String id;
    private final ModConfig view = new ModConfig();

    private ProfileOverrides(String id) {
        this.id = id;
        view.profile = id;
        view.autoSeason = false;
    }

    public static AutoCloseable push(String id) {
        if (ParticleProfileRegistry.get(id).textures().isEmpty()) {
            throw new IllegalArgumentException("Unavailable Everfall profile: " + id);
        }
        var entry = new ProfileOverrides(id);
        STACK.add(entry);
        return () -> STACK.remove(entry);
    }

    // Re-resolve on reload. A missing pack must not hide an older active override.
    private static ProfileOverrides active() {
        for (int i = STACK.size() - 1; i >= 0; i--) {
            var entry = STACK.get(i);
            if (!ParticleProfileRegistry.get(entry.id).textures().isEmpty()) return entry;
        }
        return null;
    }

    public static ParticleProfile profile() {
        var entry = active();
        return entry == null ? ModConfigBootstrap.profile() : ParticleProfileRegistry.get(entry.id);
    }

    static ModConfig config() {
        var entry = active();
        var user = ModConfigBootstrap.config();
        return entry == null ? user : entry.apply(user, ParticleProfileRegistry.get(entry.id).defaults());
    }

    private ModConfig apply(ModConfig user, ParticleProfile.Defaults defaults) {
        view.enabled = user.enabled;
        view.showInWorld = user.showInWorld;
        view.masterVolume = user.masterVolume;
        view.pixelMode = user.pixelMode;
        view.showParticleCount = user.showParticleCount;
        view.additionalProfiles = user.additionalProfiles;
        view.maxParticles = defaults.maxParticles();
        view.wind = defaults.wind();
        view.gravity = defaults.gravity();
        view.backgroundParticles = defaults.backgroundParticles() == null
                ? user.backgroundParticles : defaults.backgroundParticles();
        view.interactionEnabled = !view.backgroundParticles && (defaults.interactionEnabled() == null
                ? user.interactionEnabled : defaults.interactionEnabled());
        return view;
    }
}
