package com.miiickey.kubejei.kubejs;

import com.miiickey.kubejei.kubejs.event.KubeJEIAddCategoryEvent;
import com.miiickey.kubejei.kubejs.event.KubeJEIAddRecipeEvent;
import com.miiickey.kubejei.kubejs.event.KubeJEISubtypesEvent;
import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventHandler;

public interface KubeJEIEvents {
    EventGroup GROUP = EventGroup.of("KubeJEIEvents");

    EventHandler SUBTYPES = GROUP.client("subtypes", () -> KubeJEISubtypesEvent.class);
    EventHandler CATEGORIES = GROUP.client("categories", () -> KubeJEIAddCategoryEvent.class);
    EventHandler RECIPES = GROUP.client("recipes", () -> KubeJEIAddRecipeEvent.class);
}
