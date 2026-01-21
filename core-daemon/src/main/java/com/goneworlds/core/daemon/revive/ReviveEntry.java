package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.progression.ReviveProgression;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/6/25
 */

public record ReviveEntry(
        @NotNull ReviveArea area,
        @NotNull GamePlayer initiator,
        @NotNull GamePlayer target,
        @NotNull ReviveProgression progression
) {

    @Override
    public boolean equals(Object obj) {
        return obj instanceof ReviveEntry entry &&
                entry.initiator.id().equals(this.initiator.id()) &&
                entry.target.id().equals(this.target.id());
    }
}
