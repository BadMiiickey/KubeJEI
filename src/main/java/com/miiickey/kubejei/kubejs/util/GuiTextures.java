package com.miiickey.kubejei.kubejs.util;

import com.miiickey.kubejei.KubeJEI;
import com.miiickey.kubejei.kubejs.KubeJEIScreenElement;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public enum GuiTextures implements KubeJEIScreenElement {
    BOOKMARK_LIST_BACKGROUND("bookmark_list_background", 0, 0, 64, 64),
    BOOKMARK_LIST_SLOT_BACKGROUND("bookmark_list_slot_background", 0, 0, 18, 18),
    BREWING_STAND_ARROW("brewing_stand_arrow", 0, 0, 7, 27),
    BREWING_STAND_BACKGROUND("brewing_stand_background", 0, 0, 64, 60),
    BREWING_STAND_BLAZE_HEAT("brewing_stand_blaze_heat", 0, 0, 18, 4),
    BREWING_STAND_BUBBLES("brewing_stand_bubbles", 0, 0, 11, 28),
    BUTTON_DISABLED("button_disabled", 0, 0, 20, 20),
    BUTTON_ENABLED("button_enabled", 0, 0, 20, 20),
    BUTTON_HIGHLIGHT("button_highlight", 0, 0, 20, 20),
    BUTTON_PRESSED("button_pressed", 0, 0, 20, 20),
    BUTTON_PRESSED_HIGHLIGHT("button_pressed_highlight", 0, 0, 20, 20),
    BUTTON_PRESSED_HIGHLIGHTED("button_pressed_highlighted", 0, 0, 20, 20),
    CATALYST_TAB("catalyst_tab", 0, 0, 28, 28),
    GUI_BACKGROUND("gui_background", 0, 0, 64, 64),
    INGREDIENT_LIST_BACKGROUND("ingredient_list_background", 0, 0, 64, 64),
    INGREDIENT_LIST_SLOT_BACKGROUND("ingredient_list_slot_background", 0, 0, 18, 18),
    OUTPUT_SLOT("output_slot", 0, 0, 26, 26),
    RECIPE_ARROW("recipe_arrow", 0, 0, 22, 16),
    RECIPE_ARROW_FILLED("recipe_arrow_filled", 0, 0, 22, 16),
    RECIPE_CATALYST_SLOT_BACKGROUND("recipe_catalyst_slot_background", 0, 0, 18, 18),
    RECIPE_OPTIONS_TAB("recipe_options_tab", 0, 0, 28, 28),
    RECIPE_PLUS_SIGN("recipe_plus_sign", 0, 0, 13, 13),
    RECIPE_PREVIEW_BACKGROUND("recipe_preview_background", 0, 0, 64, 64),
    SCROLLBAR_BACKGROUND("scrollbar_background", 0, 0, 14, 50),
    SCROLLBAR_MARKER("scrollbar_marker", 0, 0, 12, 15),
    SEARCH_BACKGROUND("search_background", 0, 0, 20, 20),
    SINGLE_RECIPE_BACKGROUND("single_recipe_background", 0, 0, 64, 64),
    SLOT("slot", 0, 0, 18, 18),
    TAB_SELECTED("tab_selected", 0, 0, 24, 24),
    TAB_UNSELECTED("tab_unselected", 0, 0, 24, 24)
    ;

    private static final String GUI_PATH = "textures/jei/atlas/gui/";
    private final ResourceLocation location;
    private final int startX;
    private final int startY;
    private final int width;
    private final int height;

    GuiTextures(String path, int startX, int startY, int width, int height) {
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
        return ResourceLocation.fromNamespaceAndPath("jei", GUI_PATH + path + ".png");
    }
}
