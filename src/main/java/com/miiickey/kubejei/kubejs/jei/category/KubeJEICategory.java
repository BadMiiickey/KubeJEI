package com.miiickey.kubejei.kubejs.jei.category;

import com.miiickey.kubejei.kubejs.jei.recipe.KubeJEIRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class KubeJEICategory implements IRecipeCategory<KubeJEIRecipe> {
    private final KubeJEICategoryBuilder builder;
    private final IDrawable icon;
    private final RecipeType<KubeJEIRecipe> recipeType;
    private final IGuiHelper guiHelper;
    private final IDrawable background;
    private final int width;
    private final int height;

    public KubeJEICategory(KubeJEICategoryBuilder builder, IGuiHelper guiHelper) {
        this.builder = builder;

        ResourceLocation id = builder.getId();
        ItemStack icon = builder.getIcon();
        ResourceLocation backgroundTexture = builder.getBackgroundTexture();
        this.width = builder.getWidth();
        this.height = builder.getHeight();
        this.icon = guiHelper.createDrawableItemStack(icon);
        this.recipeType = RecipeType.create(id.getNamespace(), id.getPath(), KubeJEIRecipe.class);
        this.guiHelper = guiHelper;

        if (backgroundTexture != null) {
            this.background = guiHelper.createDrawable(backgroundTexture, 0, 0, width, height);
        } else {
            this.background = null;
        }
    }

    public KubeJEICategoryBuilder getBuilder() {
        return builder;
    }

    @Override
    public @NotNull RecipeType<KubeJEIRecipe> getRecipeType() {
        return recipeType;
    }

    @Override
    public @NotNull Component getTitle() {
        return builder.getTitle();
    }

    @Override
    public @Nullable IDrawable getIcon() {
        if (builder.getIcon() == null && builder.getIconSupplier() == null) return null;
        if (builder.getIcon() == null) return builder.getIconSupplier().get();
        return icon;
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
    public ResourceLocation getRegistryName(KubeJEIRecipe recipe) {
        return recipe.getId();
    }

    @Override
    public void setRecipe(@NotNull IRecipeLayoutBuilder iRecipeLayoutBuilder, KubeJEIRecipe recipe, @NotNull IFocusGroup iFocusGroup) {
        recipe.apply(iRecipeLayoutBuilder, guiHelper);
    }

    @Override
    public void draw(@NotNull KubeJEIRecipe recipe, @NotNull IRecipeSlotsView recipeSlotsView, @NotNull GuiGraphics graphics, double mouseX, double mouseY) {
        if (background != null) background.draw(graphics);
        if (builder.getDrawHandler() == null) return;

        builder.getDrawHandler().draw(recipe, recipeSlotsView, graphics, mouseX, mouseY);
    }
}
