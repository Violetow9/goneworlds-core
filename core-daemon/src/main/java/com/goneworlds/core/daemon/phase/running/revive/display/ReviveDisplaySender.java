package com.goneworlds.core.daemon.phase.running.revive.display;

import com.goneworlds.core.daemon.phase.running.revive.area.ReviveArea;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 19/02/2025
 */

public interface ReviveDisplaySender {
    @NotNull ReviveDisplayEntry sendDisplay(@NotNull ReviveArea area,
                                            @NotNull UUID playerId);
}
