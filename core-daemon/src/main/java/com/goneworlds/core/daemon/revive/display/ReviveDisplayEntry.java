package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.UUID;

/**
 * Created by Violetow9 on 17/02/2025
 */

public record ReviveDisplayEntry(
        @NotNull GamePlayer initiator,
        @NotNull ReviveDisplay textDisplay,
        @NotNull Map<UUID, ReviveDisplay> teammateDisplays
) {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveDisplayEntry.class);
    
    public void addTeammateDisplay(@NotNull UUID teammateId, @NotNull ReviveDisplay display) {
        this.teammateDisplays.put(teammateId, display);
    }

    public void removeTeammateDisplay(@NotNull UUID teammateId) {
        ReviveDisplay display = this.teammateDisplays.get(teammateId);
        if (display == null) {
            LOGGER.warn("Attempted to remove non-existent teammate display for teammateId: {}", teammateId);
            return;
        }
        display.removeHandler().handleRemove();
        this.teammateDisplays.remove(teammateId);
    }
}
