package com.miiickey.kubejei.kubejs.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.latvian.mods.kubejs.client.KubeJSClient;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;

@EventBusSubscriber
public class KubeJEIReloadCommand {

    @SubscribeEvent
    public static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(LiteralArgumentBuilder.<CommandSourceStack>literal("kubejei")
                .then(LiteralArgumentBuilder.<CommandSourceStack>literal("reload")
                        .executes(KubeJEIReloadCommand::reload))
        );
    }

    private static int reload(CommandContext<CommandSourceStack> context) {
        CommandSourceStack sourceStack = context.getSource();
        Minecraft mc = Minecraft.getInstance();

        mc.submit(KubeJSClient::reloadClientScripts)
                .thenAccept(v -> {
                    if (mc.player != null) {
                        mc.player.connection.sendCommand("reload");
                    }
                })
                .exceptionally(e -> null);
        return Command.SINGLE_SUCCESS;
    }
}
