package com.miiickey.kubejei.kubejs.event;

import com.miiickey.kubejei.kubejs.jei.category.KubeJEICategoryBuilder;
import dev.latvian.mods.kubejs.event.KubeEvent;
import dev.latvian.mods.rhino.util.HideFromJS;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public class KubeJEIAddCategoryEvent implements KubeEvent {
    private final List<KubeJEICategoryBuilder> categories = new ArrayList<>();

    public KubeJEICategoryBuilder create(ResourceLocation id) {
        KubeJEICategoryBuilder builder = new KubeJEICategoryBuilder(id);

        categories.add(builder);
        return builder;
    }

    @HideFromJS
    public List<KubeJEICategoryBuilder> getCategories() {
        return categories;
    }
}
