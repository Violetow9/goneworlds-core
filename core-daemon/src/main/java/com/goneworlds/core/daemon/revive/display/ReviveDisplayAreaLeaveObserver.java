package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaLeaveObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 2/25/25
 */

@Singleton
public class ReviveDisplayAreaLeaveObserver implements ReviveAreaLeaveObserver {
    private final ReviveDisplayRepository reviveDisplayRepository;

    @Inject
    public ReviveDisplayAreaLeaveObserver(ReviveDisplayRepository reviveDisplayRepository) {
        this.reviveDisplayRepository = reviveDisplayRepository;
    }

    @Override
    public void onLeave(@NotNull ReviveArea area, @NotNull UUID playerId) {
        ReviveDisplayEntry reviveDisplayEntry = this.reviveDisplayRepository
                .findByPlayerId(playerId)
                .orElse(null);
        if (reviveDisplayEntry == null) {
            return;
        }

        for (ReviveDisplay display : reviveDisplayEntry.displays().values()) {
            display.removeHandler().handleRemove();
        }

        this.reviveDisplayRepository.remove(playerId);
    }
}
