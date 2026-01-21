package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaLeaveObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

/**
 * Created by Violetow9 on 2/25/25
 */

@Singleton
public class ReviveProgressionAreaLeaveObserver implements ReviveAreaLeaveObserver {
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
    public void onLeave(@NotNull ReviveArea area, @NotNull UUID playerId) {
        ReviveEntry reviveEntry = this.reviveEntryRepository.getByPlayerId(playerId).orElseThrow(() -> {
            LOGGER.error("No revive entry found for player {} on area leave", playerId);
            return new IllegalStateException("No revive entry found for player " + playerId);
        });
        this.reviveProgressionService.stopProgression(reviveEntry);
    }
}
