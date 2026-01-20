package com.goneworlds.core.daemon.revive.executor;

import com.goneworlds.core.daemon.revive.ReviveEntry;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/10/25
 */

public interface ReviveExecution {
    void revive(@NotNull ReviveEntry reviveEntry);
}
