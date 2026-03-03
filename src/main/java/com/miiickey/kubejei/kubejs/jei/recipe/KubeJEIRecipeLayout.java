package com.miiickey.kubejei.kubejs.jei.recipe;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.RecipeIngredientRole;

public record KubeJEIRecipeLayout(IRecipeLayoutBuilder builder, IGuiHelper guiHelper) {
    public KubeJEIRecipeSlot addInput(int x, int y) {
        IRecipeSlotBuilder slotBuilder = builder.addInputSlot(x, y);

        return new KubeJEIRecipeSlot(slotBuilder, guiHelper);
    }

    public KubeJEIRecipeSlot addOutput(int x, int y) {
        IRecipeSlotBuilder slotBuilder = builder.addOutputSlot(x, y);

        return new KubeJEIRecipeSlot(slotBuilder, guiHelper);
    }

    public KubeJEIRecipeSlot addCatalyst(int x, int y) {
        IRecipeSlotBuilder slotBuilder = builder.addSlot(RecipeIngredientRole.CATALYST, x, y);

        return new KubeJEIRecipeSlot(slotBuilder, guiHelper);
    }

    public KubeJEIRecipeSlot addRenderOnly(int x, int y) {
        IRecipeSlotBuilder slotBuilder = builder.addSlot(RecipeIngredientRole.RENDER_ONLY, x, y);

        return new KubeJEIRecipeSlot(slotBuilder, guiHelper);
    }
}
