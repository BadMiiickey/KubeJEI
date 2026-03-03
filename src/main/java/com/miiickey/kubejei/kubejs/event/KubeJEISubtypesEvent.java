package com.miiickey.kubejei.kubejs.event;

import dev.latvian.mods.kubejs.event.KubeEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KubeJEISubtypesEvent implements KubeEvent {
    private final List<ItemStack> hiddenItems = new ArrayList<>();
    private final List<ItemStack> addedItems = new ArrayList<>();

    public void hide(Ingredient ingredient) {
        hiddenItems.addAll(Arrays.asList(ingredient.getItems()));
    }

    public void add(Ingredient ingredient) {
        addedItems.addAll(Arrays.asList(ingredient.getItems()));
    }

    public List<ItemStack> getHiddenItems() {
        return hiddenItems;
    }

    public List<ItemStack> getAddedItems() {
        return addedItems;
    }
}