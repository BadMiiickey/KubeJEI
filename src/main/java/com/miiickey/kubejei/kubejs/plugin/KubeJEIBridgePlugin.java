package com.miiickey.kubejei.kubejs.plugin;

import com.miiickey.kubejei.KubeJEI;
import com.miiickey.kubejei.kubejs.KubeJEIEvents;
import com.miiickey.kubejei.kubejs.event.KubeJEIAddCategoryEvent;
import com.miiickey.kubejei.kubejs.event.KubeJEIAddRecipeEvent;
import com.miiickey.kubejei.kubejs.event.KubeJEISubtypesEvent;
import com.miiickey.kubejei.kubejs.jei.category.KubeJEICategory;
import com.miiickey.kubejei.kubejs.jei.category.KubeJEICategoryBuilder;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IIngredientManager;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public class KubeJEIBridgePlugin implements IModPlugin {
    private final List<KubeJEICategory> categories = new ArrayList<>();

    @Override
    public @NotNull ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(KubeJEI.MOD_ID, "bridge");
    }

    @Override
    public void registerCategories(@NotNull IRecipeCategoryRegistration registration) {
        KubeJEIAddCategoryEvent event = new KubeJEIAddCategoryEvent();

        KubeJEIEvents.CATEGORIES.post(event);
        categories.clear();

        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();

        for (KubeJEICategoryBuilder builder : event.getCategories()) {
            KubeJEICategory category = new KubeJEICategory(builder, guiHelper);

            categories.add(category);
            registration.addRecipeCategories(category);
        }
    }

    @Override
    public void registerRecipeCatalysts(@NotNull IRecipeCatalystRegistration registration) {
        for (KubeJEICategory category : categories) {
            registration.addRecipeCatalysts(category.getRecipeType(), VanillaTypes.ITEM_STACK, category.getBuilder().getCatalysts());
        }
    }

    @Override
    public void registerRecipes(@NotNull IRecipeRegistration registration) {
        KubeJEIAddRecipeEvent event = new KubeJEIAddRecipeEvent();

        KubeJEIEvents.RECIPES.post(event);

        for (KubeJEICategory category : categories) {
            registration.addRecipes(category.getRecipeType(), event.getRecipes(category.getBuilder().getId()));
        }

        KubeJEISubtypesEvent subtypesEvent = new KubeJEISubtypesEvent();
        KubeJEIEvents.SUBTYPES.post(subtypesEvent);

        IIngredientManager ingredientManager = registration.getIngredientManager();

        ingredientManager.removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, subtypesEvent.getHiddenItems());
        ingredientManager.addIngredientsAtRuntime(VanillaTypes.ITEM_STACK, subtypesEvent.getAddedItems());
    }
}
