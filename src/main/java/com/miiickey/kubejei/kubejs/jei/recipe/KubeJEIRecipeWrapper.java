package com.miiickey.kubejei.kubejs.jei.recipe;

import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.function.Consumer;

public record KubeJEIRecipeWrapper(List<KubeJEIRecipe> recipes) {
    public KubeJEIRecipeWrapper add(Consumer<KubeJEIRecipeLayout> layout) {
        KubeJEIRecipe recipe = new KubeJEIRecipe(layout);

        recipes.add(recipe);
        return this;
    }

    public KubeJEIRecipeWrapper add(ResourceLocation id, Consumer<KubeJEIRecipeLayout> layout) {
        KubeJEIRecipe recipe = new KubeJEIRecipe(layout);
        ResourceLocation recipeId = id.toString().contains(":") ?
                id : ResourceLocation.fromNamespaceAndPath("kubejei", id.toString());

        recipe.setId(recipeId);
        recipes.add(recipe);
        return this;
    }
}
