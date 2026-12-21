//? if >=26.1 {
package com.yori3o.everfall.mc.mixin;

import java.util.Map;

import com.yori3o.everfall.mc.compat.DebugParticleCount;
import com.yori3o.everfall.mc.compat.Ids;

import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugScreenEntries.class)
public abstract class DebugParticleCountMixin {

    //? if >=26.4 {
    /*@Inject(method = "bootstrap", at = @At("TAIL"))
    private static void everfall$register(net.minecraft.core.WritableRegistry<DebugScreenEntry> registry,
                                          CallbackInfo callback) {
        net.minecraft.core.Registry.register(registry, Ids.parse("everfall:particle_count"), new DebugParticleCount());
    }
    *///? } else {
    @Shadow
    @Final
    private static Map<Identifier, DebugScreenEntry> ENTRIES_BY_ID;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void everfall$register(CallbackInfo callback) {
        // Missing entries default to NEVER; leave vanilla profiles and saved user statuses untouched.
        ENTRIES_BY_ID.put(Ids.parse("everfall:particle_count"), new DebugParticleCount());
    }
    //? }
}
//? } else {
/*package com.yori3o.everfall.mc.mixin;

import java.util.ArrayList;
import java.util.List;

import com.yori3o.everfall.mc.compat.DebugParticleCount;

import net.minecraft.client.gui.components.DebugScreenOverlay;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DebugScreenOverlay.class)
public abstract class DebugParticleCountMixin {

    @Inject(method = "getGameInformation", at = @At("RETURN"), cancellable = true)
    private void everfall$counter(CallbackInfoReturnable<List<String>> callback) {
        String line = DebugParticleCount.line();

        if (line == null) return;

        List<String> lines = new ArrayList<>(callback.getReturnValue());
        lines.add(line);
        callback.setReturnValue(lines);
    }
}
*///? }
