package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaEnterObserver;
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
public class ReviveDisplayAreaEnterObserver implements ReviveAreaEnterObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveDisplayAreaEnterObserver.class);

    private final ReviveDisplaySender reviveDisplaySender;
    private final ReviveDisplayRepository reviveDisplayRepository;

    @Inject
    public ReviveDisplayAreaEnterObserver(
            ReviveDisplaySender reviveDisplaySender,
            ReviveDisplayRepository reviveDisplayRepository
    ) {
        this.reviveDisplaySender = reviveDisplaySender;
        this.reviveDisplayRepository = reviveDisplayRepository;
    }

    @Override
    public void onEnter(@NotNull ReviveArea area, @NotNull UUID playerId) {
        try {
            ReviveDisplayEntry displayEntry = this.reviveDisplaySender.sendDisplay(area, playerId);
            this.reviveDisplayRepository.save(playerId, displayEntry);
        } catch (IllegalStateException e) {
            LOGGER.warn("Could not send revive display for player {}: {}", playerId, e.getMessage());
        }
    }
}
