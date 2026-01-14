package com.goneworlds.core.daemon.revive;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/10/25
 */

public interface ReviveExecutor {
    void revive(@NotNull ReviveEntry reviveEntry);
}
