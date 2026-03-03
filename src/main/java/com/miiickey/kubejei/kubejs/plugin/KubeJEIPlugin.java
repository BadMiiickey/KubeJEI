package com.miiickey.kubejei.kubejs.plugin;

import com.miiickey.kubejei.kubejs.KubeJEIEvents;
import com.miiickey.kubejei.kubejs.util.GuiTextures;
import com.miiickey.kubejei.kubejs.util.IconTextures;
import dev.latvian.mods.kubejs.event.EventGroupRegistry;
import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.script.BindingRegistry;

public class KubeJEIPlugin implements KubeJSPlugin {
    public void registerEvents(EventGroupRegistry registry) {
        registry.register(KubeJEIEvents.GROUP);
    }

    public void registerBindings(BindingRegistry registry) {
        registry.add("IconTextures", IconTextures.class);
        registry.add("GuiTextures", GuiTextures.class);
    }
}
