package com.chametzz.client.mixin

import com.chametzz.client.CobblemonMountKeybindsClient
import com.chametzz.client.HorseSprintState
import com.cobblemon.mod.common.api.riding.behaviour.types.land.HorseBehaviour
import com.cobblemon.mod.common.api.riding.behaviour.types.land.HorseState
import net.minecraft.client.MinecraftClient
import net.minecraft.entity.player.PlayerEntity
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(HorseBehaviour::class)
class HorseBehaviourMixin {

    @Inject(method = ["handleSprinting"], at = [At("HEAD")], cancellable = true)
    fun onHandleSprinting(state: HorseState, driver: PlayerEntity, ci: CallbackInfo) {
        val customKey = CobblemonMountKeybindsClient.sprintKey
        val isLocal = driver === MinecraftClient.getInstance().player

        // Solo el jugador local controla su propio toggle
        if (isLocal) {
            val currentlyPressed = customKey.isPressed
            val justPressed = currentlyPressed && !HorseSprintState.wasPressedLastTick

            if (justPressed) {
                val current = HorseSprintState.toggledStates[state] == true
                HorseSprintState.toggledStates[state] = !current

                // Al apagar el toggle, forzar paro inmediato
                if (!HorseSprintState.toggledStates[state]!!) {
                    state.sprinting.set(false)
                    state.sprintToggleable.set(false)
                    state.sprintTickTimer.set(0)
                }
            }
        }

        val isToggled = HorseSprintState.toggledStates[state] == true

        if (isToggled) {
            if (state.stamina.get() > 0.0f) {
                state.sprinting.set(true)
                state.sprintToggleable.set(true)
            } else {
                // Sin estamina → apagar toggle automáticamente
                state.sprinting.set(false)
                state.sprintToggleable.set(false)
                HorseSprintState.toggledStates[state] = false
            }
            state.sprintTickTimer.set(0)
            state.forwardHeldLastTick.set(true)
            ci.cancel()
            return
        }

        // Si no está toggled, dejamos que Cobblemon haga lo suyo (sprint vanilla con Ctrl o doble toque en W)
    }
}