package com.chametzz.client

import com.cobblemon.mod.common.api.riding.behaviour.types.land.HorseState
import java.util.WeakHashMap

object HorseSprintState {
    val toggledStates = WeakHashMap<HorseState, Boolean>()
    var wasPressedLastTick = false
}