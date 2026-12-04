package com.necro.horde.encounters.common.util;

import com.cobblemon.mod.common.battles.BattleStartResult;
import org.jetbrains.annotations.Nullable;

public record HordeResult(boolean isCancelled, @Nullable BattleStartResult result) {
    public static HordeResult none() {
        return new HordeResult(false, null);
    }

    public static HordeResult cancelled() {
        return new HordeResult(true, null);
    }

    public static HordeResult started(BattleStartResult result) {
        return new HordeResult(false, result);
    }
}
