package com.chametzz.client.mixin

import com.chametzz.client.CobblemonMountKeybindsClient
import com.cobblemon.mod.common.api.riding.behaviour.types.air.BirdBehaviour
import com.cobblemon.mod.common.api.riding.behaviour.types.air.GliderBehaviour
import com.cobblemon.mod.common.api.riding.behaviour.types.air.RocketBehaviour
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.ModifyVariable


@Mixin(RocketBehaviour::class)
class RocketBehaviourMixin {

    @ModifyVariable(method = ["rotationOnMouseXY"], at = [At("HEAD")], argsOnly = true, ordinal = 0)
    fun modifyMouseY(mouseY: Double): Double = when {
        CobblemonMountKeybindsClient.cameraUpKey.isPressed -> -10.0
        CobblemonMountKeybindsClient.cameraDownKey.isPressed -> 10.0
        else -> mouseY
    }

    @ModifyVariable(method = ["rotationOnMouseXY"], at = [At("HEAD")], argsOnly = true, ordinal = 1)
    fun modifyMouseX(mouseX: Double): Double = when {
        CobblemonMountKeybindsClient.cameraRightKey.isPressed -> 10.0
        CobblemonMountKeybindsClient.cameraLeftKey.isPressed -> -10.0
        else -> mouseX
    }
}