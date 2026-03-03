package com.miiickey.kubejei.kubejs.jei.recipe;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.Arrays;
import java.util.List;

public record KubeJEIRecipeSlot(IRecipeSlotBuilder builder, IGuiHelper guiHelper) {
    public KubeJEIRecipeSlot addItemStack(ItemStack itemStack) {
        builder.addItemStack(itemStack);
        return this;
    }

    public KubeJEIRecipeSlot addIngredient(Ingredient ingredient) {
        builder.addIngredients(VanillaTypes.ITEM_STACK, Arrays.stream(ingredient.getItems()).toList());
        return this;
    }

    public KubeJEIRecipeSlot addFluidStack(FluidStack fluidStack) {
        builder.addFluidStack(fluidStack.getFluid());
        return this;
    }

    public KubeJEIRecipeSlot setTooltip(List<Component> tooltip) {
        builder.addRichTooltipCallback((iRecipeSlotView, iTooltipBuilder) -> {
            iTooltipBuilder.addAll(tooltip);
        });
        return this;
    }

    public KubeJEIRecipeSlot setSlotName(String name) {
        builder.setSlotName(name);
        return this;
    }

    public KubeJEIRecipeSlot setStandardSlotBackground() {
        builder.setStandardSlotBackground();
        return this;
    }

    public KubeJEIRecipeSlot setOutputSlotBackground() {
        builder.setOutputSlotBackground();
        return this;
    }

    public KubeJEIRecipeSlot setBackground(ResourceLocation texture, int u, int v, int width, int height) {
        IDrawable background = guiHelper.createDrawable(texture, u, v, width, height);

        builder.setBackground(background, 0, 0);
        return this;
    }

    public KubeJEIRecipeSlot setOverlay(ResourceLocation texture, int u, int v, int width, int height) {
        IDrawable overlay = guiHelper.createDrawable(texture, u, v, width, height);

        builder.setOverlay(overlay, 0, 0);
        return this;
    }
}
