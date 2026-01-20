package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaLeaveObserver;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

/**
 * Created by Violetow9 on 2/25/25
 */

public class ReviveProgressionAreaLeaveObserver implements ReviveAreaLeaveObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveProgressionAreaLeaveObserver.class);

    private final ReviveEntryRepository reviveEntryRepository;

    @Inject
    public ReviveProgressionAreaLeaveObserver(ReviveEntryRepository reviveEntryRepository) {
        this.reviveEntryRepository = reviveEntryRepository;
    }

    @Override
    public void onLeave(@NotNull ReviveArea area, @NotNull UUID playerId) {
        this.reviveEntryRepository.remove(playerId);
        LOGGER.info("Player {} left the area, revive interrupted !", playerId);
    }
}
