plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.3-fabric"

// See https://stonecutter.kikugie.dev/wiki/config/params
stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    // Makes version- and loader-specific properties apply from `stoncutter.properties.toml`
    properties {
        tags(version, loader)
    }

    // Adds constants to Stonecutter comments (i.e. for `//? if fabric {...`)
    constants {
        match(loader, "fabric", "neoforge")
    }

    swaps["mod_version"] = "\"${properties.get<String>("mod.version")}\";"
    swaps["minecraft"] = "\"${node.metadata.version}\";"
    constants["release"] = properties.get<String>("mod.id") != "template"
    dependencies["fapi"] = properties.getOrNull<String>("deps.fabric_api") ?: "0"

    replacements {
        string(current.parsed >= "26.4") {
            replace("net.minecraft.client.renderer.RenderPipelines", "net.minecraft.client.renderer.pipeline.RenderPipelines")
            replace("RenderPipelines.GUI_TEXTURED", "net.minecraft.client.gui.GuiPipeline.TEXTURED")
            replace("widget.visible", "widget.isVisible()")
            replace("output.addLine(", "output.addPriorityLine(")
            replace("sound.getSound() == SoundManager.EMPTY_SOUND", "sound.getSound() == null")
            replace("resolvedEvent == null ? SoundManager.EMPTY_SOUND", "resolvedEvent == null ? null")
            replace("com.yori3o.everfall.mc.ProfileSoundEvents.get(cues.soundIdAt(index))", "net.minecraft.core.Holder.direct(com.yori3o.everfall.mc.ProfileSoundEvents.get(cues.soundIdAt(index)))")
            replace("GuiGraphicsExtractor;IIF)V", "GuiGraphicsExtractor;)V")
            replace("extractPanorama(Lnet/minecraft/client/gui/GuiGraphicsExtractor;F)V", "extractPanorama(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V")
            replace("GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick,", "GuiGraphicsExtractor graphics,")
            replace("(Screen) (Object) this, mouseX, mouseY", "(Screen) (Object) this, graphics.mouseX(), graphics.mouseY()")
            replace("(Screen) (Object) this, graphics, mouseX, mouseY", "(Screen) (Object) this, graphics, graphics.mouseX(), graphics.mouseY()")
            replace("client.mouseHandler.xpos() * screen.width / Math.max(1, window.getScreenWidth())", "client.mouseHandler.getScaledXPos(window)")
            replace("client.mouseHandler.ypos() * screen.height / Math.max(1, window.getScreenHeight())", "client.mouseHandler.getScaledYPos(window)")
        }
        string(current.parsed >= "1.21.11") {
            replace("ResourceLocation", "Identifier")
        }

        string(current.parsed >= "26.1") {
            replace("classTweaker v2 named", "classTweaker v2 official")
        }
    }
}
