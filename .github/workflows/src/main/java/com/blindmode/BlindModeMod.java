package com.blindmode;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BlindModeMod implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("BlindMode");

    // Кнопка: правый Ctrl
    public static final KeyBinding TOGGLE_BINDING = new KeyBinding(
        "key.blindmode.toggle",
        GLFW.GLFW_KEY_RIGHT_CONTROL,
        "category.blindmode"
    );

    private long lastUseTime = 0;
    private static final long COOLDOWN_MS = 15000; // 15 секунд кулдаун
    private static final int DURATION_TICKS = 200; // 10 секунд (20 тиков в секунду)

    @Override
    public void onInitializeClient() {
        LOGGER.info("Blind Mode loaded. Press Right CTRL to toggle blindness.");
        // Регистрируем слушатель тиков (чтобы кнопка работала)
        ClientTickListener.register();
    }

    // Этот метод будет вызываться каждый тик игры
    public static void onTick() {
        if (TOGGLE_BINDING.isPressed()) {
            long now = System.currentTimeMillis();
            if (now - lastUseTime >= COOLDOWN_MS) {
                lastUseTime = now;
                activateBlindness();
            }
        }
    }

    private static void activateBlindness() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        client.player.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, DURATION_TICKS, 0, false, false));
        System.out.println("[Blind Mode] Blindness activated for 10 seconds.");
    }
}
