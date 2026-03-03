package com.miiickey.kubejei.kubejs.jei.category;

import com.miiickey.kubejei.kubejs.jei.recipe.KubeJEIRecipe;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class KubeJEICategoryBuilder {
    private final ResourceLocation id;
    private Component title;
    private ItemStack icon;
    private Supplier<IDrawable> iconSupplier;
    private ResourceLocation backgroundTexture;
    private int width = 160;
    private int height = 90;
    private final List<ItemStack> catalysts = new ArrayList<>();
    private KubeJEIDrawHandler drawHandler;

    public KubeJEICategoryBuilder(ResourceLocation id) {
        this.id = id;
        this.title = Component.literal(id.getPath());
        this.icon = ItemStack.EMPTY;
    }

    public KubeJEICategoryBuilder setTitle(Component title) {
        this.title = title;
        return this;
    }

    public KubeJEICategoryBuilder setIcon(ItemStack icon) {
        this.icon = icon;
        return this;
    }

    public KubeJEICategoryBuilder setIcon(Supplier<IDrawable> iconSupplier) {
        this.iconSupplier = iconSupplier;
        return this;
    }

    public KubeJEICategoryBuilder setBackgroundTexture(ResourceLocation backgroundTexture) {
        this.backgroundTexture = backgroundTexture;
        return this;
    }

    public KubeJEICategoryBuilder setSize(int width, int height) {
        this.width = width;
        this.height = height;
        return this;
    }

    public KubeJEICategoryBuilder addCatalyst(ItemStack catalyst) {
        this.catalysts.add(catalyst);
        return this;
    }

    public KubeJEICategoryBuilder addCatalysts(List<ItemStack> catalysts) {
        this.catalysts.addAll(catalysts);
        return this;
    }

    public KubeJEICategoryBuilder setDrawHandler(KubeJEIDrawHandler drawHandler) {
        this.drawHandler = drawHandler;
        return this;
    }

    public ResourceLocation getId() {
        return id;
    }

    public Component getTitle() {
        return title;
    }

    public ItemStack getIcon() {
        return icon;
    }

    public Supplier<IDrawable> getIconSupplier() {
        return iconSupplier;
    }

    public ResourceLocation getBackgroundTexture() {
        return backgroundTexture;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public List<ItemStack> getCatalysts() {
        return catalysts;
    }

    public KubeJEIDrawHandler getDrawHandler() {
        return drawHandler;
    }

    @FunctionalInterface
    public interface KubeJEIDrawHandler {
        void draw(KubeJEIRecipe recipe, IRecipeSlotsView slotView, GuiGraphics graphics, double x, double y);
    }
}
