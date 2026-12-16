package com.chametzz.client.mixin

import com.chametzz.client.CobblemonMountKeybindsClient
import com.cobblemon.mod.common.api.riding.behaviour.types.liquid.BurstBehaviour
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.ModifyVariable

@Mixin(BurstBehaviour::class)
class BurstBehaviourMixin {

    @ModifyVariable(method = ["rotationOnMouseXY"], at = [At("HEAD")], argsOnly = true, ordinal = 0)
    fun modifyMouseY(mouseY: Double): Double = when {
        // mouseY → roll en Burst
        CobblemonMountKeybindsClient.cameraRightKey.isPressed -> -2.0
        CobblemonMountKeybindsClient.cameraLeftKey.isPressed -> 2.0
        else -> mouseY
    }

    @ModifyVariable(method = ["rotationOnMouseXY"], at = [At("HEAD")], argsOnly = true, ordinal = 1)
    fun modifyMouseX(mouseX: Double): Double = when {
        // mouseX → pitch en Burst
        CobblemonMountKeybindsClient.cameraUpKey.isPressed -> 2.0
        CobblemonMountKeybindsClient.cameraDownKey.isPressed -> -2.0
        else -> mouseX
    }
}