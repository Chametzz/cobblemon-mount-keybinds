package com.chametzz.client

import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.option.KeyBinding
import net.minecraft.client.util.InputUtil
import org.lwjgl.glfw.GLFW

object CobblemonMountKeybindsClient : ClientModInitializer {

    lateinit var sprintKey: KeyBinding
        private set

    lateinit var cameraUpKey: KeyBinding
        private set
    lateinit var cameraDownKey: KeyBinding
        private set
    lateinit var cameraLeftKey: KeyBinding
        private set
    lateinit var cameraRightKey: KeyBinding
        private set

    override fun onInitializeClient() {
        sprintKey = KeyBindingHelper.registerKeyBinding(
            KeyBinding(
                "key.cobblemon-mount-keybinds.sprint",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                "category.cobblemon-mount-keybinds"
            )
        )

        cameraUpKey = KeyBindingHelper.registerKeyBinding(
            KeyBinding(
                "key.cobblemon-mount-keybinds.camera_up",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN,
                "category.cobblemon-mount-keybinds"
            )
        )
        cameraDownKey = KeyBindingHelper.registerKeyBinding(
            KeyBinding(
                "key.cobblemon-mount-keybinds.camera_down",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN,
                "category.cobblemon-mount-keybinds"
            )
        )
        cameraLeftKey = KeyBindingHelper.registerKeyBinding(
            KeyBinding(
                "key.cobblemon-mount-keybinds.camera_left",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN,
                "category.cobblemon-mount-keybinds"
            )
        )
        cameraRightKey = KeyBindingHelper.registerKeyBinding(
            KeyBinding(
                "key.cobblemon-mount-keybinds.camera_right",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN,
                "category.cobblemon-mount-keybinds"
            )
        )

        // Actualiza el estado en cada tick, así el flanco se detecta aunque no estés montado
        ClientTickEvents.END_CLIENT_TICK.register { _ ->
            HorseSprintState.wasPressedLastTick = sprintKey.isPressed
        }
    }
}