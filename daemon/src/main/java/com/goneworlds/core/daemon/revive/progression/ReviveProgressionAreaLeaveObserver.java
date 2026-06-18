package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Stops revive progression when a player leaves a revive area.
 */
@Singleton
public class ReviveProgressionAreaLeaveObserver implements ReviveAreaObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveProgressionAreaLeaveObserver.class);

    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveProgressionService reviveProgressionService;

    @Inject
    public ReviveProgressionAreaLeaveObserver(
            ReviveEntryRepository reviveEntryRepository,
            ReviveProgressionService reviveProgressionService
    ) {
        this.reviveEntryRepository = reviveEntryRepository;
        this.reviveProgressionService = reviveProgressionService;
    }

    @Override
    public void onEnter(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        // No action needed on enter
    }

    @Override
    public void onLeave(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        ReviveEntry reviveEntry = this.reviveEntryRepository.getByPlayerId(gamePlayer.id()).orElse(null);
        if (reviveEntry == null) {
            return;
        }

        LOGGER.debug("Player {} left revive area, stopping progression", gamePlayer.id());
        this.reviveProgressionService.stopProgression(reviveEntry);
    }
}
