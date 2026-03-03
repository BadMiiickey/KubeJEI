package com.miiickey.kubejei.kubejs.jei.recipe;

import dev.latvian.mods.rhino.util.HideFromJS;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import net.minecraft.resources.ResourceLocation;

import java.util.UUID;
import java.util.function.Consumer;

public class KubeJEIRecipe {
    private final Consumer<KubeJEIRecipeLayout> layout;
    private ResourceLocation id;

    public KubeJEIRecipe(Consumer<KubeJEIRecipeLayout> layout) {
        this.layout = layout;
        this.id = ResourceLocation.fromNamespaceAndPath("kubejei", UUID.randomUUID().toString());
    }

    public void setId(ResourceLocation id) {
        this.id = id;
    }

    public ResourceLocation getId() {
        return id;
    }

    @HideFromJS
    public void apply(IRecipeLayoutBuilder builder, IGuiHelper guiHelper) {
        if (layout == null) return;

        layout.accept(new KubeJEIRecipeLayout(builder, guiHelper));
    }
}
