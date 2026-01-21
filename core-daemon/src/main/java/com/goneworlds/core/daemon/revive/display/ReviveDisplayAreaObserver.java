package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReviveDisplayAreaObserver implements ReviveAreaObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveDisplayAreaObserver.class);

    private final ReviveDisplaySender reviveDisplaySender;
    private final ReviveDisplayRepository reviveDisplayRepository;

    @Inject
    public ReviveDisplayAreaObserver(ReviveDisplaySender reviveDisplaySender, ReviveDisplayRepository reviveDisplayRepository) {
        this.reviveDisplaySender = reviveDisplaySender;
        this.reviveDisplayRepository = reviveDisplayRepository;
    }

    @Override
    public void onEnter(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        try {
            ReviveDisplayEntry displayEntry = this.reviveDisplaySender.sendDisplay(area, playerId);
            this.reviveDisplayRepository.save(playerId, displayEntry);
        } catch (IllegalStateException e) {
            LOGGER.warn("Could not send revive display for player {}: {}", playerId, e.getMessage());
        }
    }

    @Override
    public void onLeave(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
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

    @Override
    public void onStay(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {

    }
}
