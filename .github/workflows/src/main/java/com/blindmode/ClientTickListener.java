package com.blindmode;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class ClientTickListener {
    public static void register() {
        // Каждый тик игры вызываем метод из главного мода
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            BlindModeMod.onTick();
        });
    }
}
