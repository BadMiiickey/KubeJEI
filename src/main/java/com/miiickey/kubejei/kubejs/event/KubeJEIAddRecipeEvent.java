package com.miiickey.kubejei.kubejs.event;

import com.miiickey.kubejei.kubejs.jei.recipe.KubeJEIRecipe;
import com.miiickey.kubejei.kubejs.jei.recipe.KubeJEIRecipeWrapper;
import dev.latvian.mods.kubejs.event.KubeEvent;
import dev.latvian.mods.rhino.util.HideFromJS;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class KubeJEIAddRecipeEvent implements KubeEvent {
    private final Map<ResourceLocation, List<KubeJEIRecipe>> recipes = new HashMap<>();

    public void modify(ResourceLocation category, Consumer<KubeJEIRecipeWrapper> wrapper) {
        List<KubeJEIRecipe> categoryRecipes = recipes.computeIfAbsent(category, k -> new ArrayList<>());
        KubeJEIRecipeWrapper recipeWrapper = new KubeJEIRecipeWrapper(categoryRecipes);

        wrapper.accept(recipeWrapper);
    }

    @HideFromJS
    public List<KubeJEIRecipe> getRecipes(ResourceLocation category) {
        return recipes.getOrDefault(category, List.of());
    }
}
