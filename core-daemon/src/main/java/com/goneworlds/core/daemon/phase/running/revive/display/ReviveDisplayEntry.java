package com.goneworlds.core.daemon.phase.running.revive.display;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.UUID;

/**
 * Created by Violetow9 on 17/02/2025
 */

public record ReviveDisplayEntry(
        @NotNull GamePlayer initiator,
        @NotNull Map<UUID, ReviveDisplay> displays
) {
}
