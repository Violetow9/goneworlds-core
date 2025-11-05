package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/10/25
 */

public interface ReviveExecutor {
    void revive(@NotNull GamePlayer executor, @NotNull GamePlayer target);
}
