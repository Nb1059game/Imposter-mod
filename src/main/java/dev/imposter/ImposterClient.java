package dev.imposter;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.network.chat.Component;

public final class ImposterClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("imp")
                .then(ClientCommandManager.argument("name", StringArgumentType.word())
                    .then(ClientCommandManager.argument("message", StringArgumentType.greedyString())
                        .executes(context -> {
                            String name = StringArgumentType.getString(context, "name");
                            String message = StringArgumentType.getString(context, "message");
                            sendTellraw(context.getSource(), "@a", vanillaChat(name, message));
                            return 1;
                        }))));

            dispatcher.register(ClientCommandManager.literal("impmsg")
                .then(ClientCommandManager.argument("to", StringArgumentType.word())
                    .then(ClientCommandManager.argument("name", StringArgumentType.word())
                        .then(ClientCommandManager.argument("message", StringArgumentType.greedyString())
                            .executes(context -> {
                                String to = StringArgumentType.getString(context, "to");
                                String name = StringArgumentType.getString(context, "name");
                                String message = StringArgumentType.getString(context, "message");
                                sendTellraw(context.getSource(), to, vanillaIncomingWhisper(name, message));
                                return 1;
                            })))));
        });
    }

    // Uses Minecraft's own translation component for the standard "<name> message" chat layout.
    private static JsonObject vanillaChat(String name, String message) {
        JsonObject component = new JsonObject();
        component.addProperty("translate", "chat.type.text");
        JsonArray args = new JsonArray();
        args.add(literal(name));
        args.add(literal(message));
        component.add("with", args);
        return component;
    }

    // Uses the vanilla incoming private-message translation and layout.
    private static JsonObject vanillaIncomingWhisper(String name, String message) {
        JsonObject component = new JsonObject();
        component.addProperty("translate", "commands.message.display.incoming");
        JsonArray args = new JsonArray();
        args.add(literal(name));
        args.add(literal(message));
        component.add("with", args);
        return component;
    }

    private static JsonObject literal(String value) {
        JsonObject component = new JsonObject();
        component.addProperty("text", value);
        return component;
    }

    private static void sendTellraw(
            net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource source,
            String target,
            JsonObject component
    ) {
        var client = source.getClient();
        if (client.getConnection() == null) {
            source.sendFeedback(Component.literal("Imposter: not connected to a server."));
            return;
        }

        // The server executes the ordinary tellraw command and enforces its normal permissions.
        client.getConnection().sendCommand("tellraw " + target + " " + component);
    }
}
