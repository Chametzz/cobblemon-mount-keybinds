package com.chametzz.client.mixin

import com.chametzz.client.CobblemonMountKeybindsClient
import com.cobblemon.mod.common.api.riding.behaviour.types.air.JetBehaviour
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.ModifyVariable

@Mixin(JetBehaviour::class)
class JetBehaviourMixin {

    @ModifyVariable(
        method = ["rotationOnMouseXY"],
        at = [At("HEAD")],
        argsOnly = true,
        ordinal = 0 // mouseY
    )
    fun modifyMouseY(mouseY: Double): Double = when {
        CobblemonMountKeybindsClient.cameraUpKey.isPressed -> -20.0
        CobblemonMountKeybindsClient.cameraDownKey.isPressed -> 20.0
        else -> mouseY
    }

    @ModifyVariable(
        method = ["rotationOnMouseXY"],
        at = [At("HEAD")],
        argsOnly = true,
        ordinal = 1 // mouseX
    )
    fun modifyMouseX(mouseX: Double): Double = when {
        CobblemonMountKeybindsClient.cameraRightKey.isPressed -> 20.0
        CobblemonMountKeybindsClient.cameraLeftKey.isPressed -> -20.0
        else -> mouseX
    }
}