package com.chametzz.client.mixin

import com.chametzz.client.CobblemonMountKeybindsClient
import com.cobblemon.mod.common.api.riding.behaviour.types.air.RocketBehaviour
import com.llamalad7.mixinextras.injector.wrapoperation.Operation
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
import net.minecraft.client.MinecraftClient
import net.minecraft.client.option.KeyBinding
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

    @WrapOperation(
        method = ["handleBoosting"],
        at = [At(value = "INVOKE", target = "Lnet/minecraft/client/option/KeyBinding;isPressed()Z")]
    )
    fun wrapIsPressed(key: KeyBinding, original: Operation<Boolean>): Boolean {
        val options = MinecraftClient.getInstance().options
        val originalValue = original.call(key)
        return when (key) {
            options.forwardKey -> originalValue || isMovingForward()
            options.sprintKey -> originalValue || CobblemonMountKeybindsClient.sprintKey.isPressed
            else -> originalValue
        }
    }

    private fun isMovingForward(): Boolean {
        val player = MinecraftClient.getInstance().player ?: return false
        return player.forwardSpeed > 0f
    }
}