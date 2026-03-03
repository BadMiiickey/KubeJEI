package com.miiickey.kubejei.kubejs;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public interface KubeJEIScreenElement {
    void render(GuiGraphics graphics, int x, int y);
    ResourceLocation getLocation();
    int getStartX();
    int getStartY();
    int getWidth();
    int getHeight();
    ResourceLocation location(String path);
}
