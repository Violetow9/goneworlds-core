package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 19/02/2025
 */

public interface ReviveDisplaySender {
    @NotNull ReviveDisplayEntry sendDisplay(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer);
}
