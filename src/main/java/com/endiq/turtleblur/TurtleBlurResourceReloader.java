package com.endiq.turtleblur;

import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.Identifier;

public final class TurtleBlurResourceReloader implements IdentifiableResourceReloadListener, SynchronousResourceReloader {

    private static final Identifier ID = Identifier.of(TurtleBlurMod.ID, "reload");

    @Override
    public Identifier getFabricId() {
        return ID;
    }

    @Override
    public void reload(ResourceManager manager) {
        TurtleBlurRenderer.invalidate();
    }
}
