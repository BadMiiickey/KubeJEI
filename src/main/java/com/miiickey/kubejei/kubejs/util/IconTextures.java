package com.miiickey.kubejei.kubejs.util;

import com.miiickey.kubejei.KubeJEI;
import com.miiickey.kubejei.kubejs.KubeJEIScreenElement;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public enum IconTextures implements KubeJEIScreenElement {
    ARROW_NEXT("arrow_next", 0, 0, 9, 9),
    ARROW_PREVIOUS("arrow_previous", 0, 0, 9, 9),
    BOOKMARK_BUTTON_DISABLED("bookmark_button_disabled", 0, 0, 16, 16),
    BOOKMARK_BUTTON_ENABLED("bookmark_button_enabled", 0, 0, 16, 16),
    BOOKMARK_FIRST("bookmark_first", 0, 0, 16, 16),
    CONFIG_BUTTON("config_button", 0, 0, 16, 16),
    CONFIG_BUTTON_CHEAT("config_button_cheat", 0, 0, 16, 16),
    CRAFTABLE_FIRST("craftable_first", 0, 0, 16, 16),
    FLAME("flame", 0, 0, 14, 14),
    FLAME_EMPTY("flame_empty", 0, 0, 14, 14),
    HISTORY_BUTTON_DISABLED("history_button_disabled", 0, 0, 16, 16),
    HISTORY_BUTTON_ENABLED("history_button_enabled", 0, 0, 16, 16),
    INFO("info", 0, 0, 16, 16),
    RECIPE_BOOKMARK("recipe_bookmark", 0, 0, 9, 9),
    RECIPE_TRANSFER("recipe_transfer", 0, 0, 7, 7),
    SHAPELESS_ICON("shapeless_icon", 0, 0, 36, 36)
    ;

    private static final String ICON_PATH = "textures/jei/atlas/gui/icons/";
    private final ResourceLocation location;
    private final int startX;
    private final int startY;
    private final int width;
    private final int height;

    IconTextures(String path, int startX, int startY, int width, int height) {
        this.location = location(path);
        this.startX = startX;
        this.startY = startY;
        this.width = width;
        this.height = height;
    }

    public void render(GuiGraphics graphics, int x, int y, int targetWidth, int targetHeight) {
        graphics.blit(location, x, y, targetWidth, targetHeight, startX, startY, width, height, width, height);
    }

    @Override
    public void render(GuiGraphics graphics, int x, int y) {
        graphics.blit(location, x, y, startX, startY, width, height, width, height);
    }

    @Override
    public ResourceLocation getLocation() {
        return location;
    }

    @Override
    public int getStartX() {
        return startX;
    }

    @Override
    public int getStartY() {
        return startY;
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public ResourceLocation location(String path) {
        return ResourceLocation.fromNamespaceAndPath("jei", ICON_PATH + path + ".png");
    }
}
