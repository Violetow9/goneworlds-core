package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

@Singleton
public class ReviveDisplayService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveDisplayService.class);

    private final ReviveDisplaySender reviveDisplaySender;
    private final ReviveDisplayRepository reviveDisplayRepository;

    @Inject
    public ReviveDisplayService(
            ReviveDisplaySender reviveDisplaySender,
            ReviveDisplayRepository reviveDisplayRepository
    ) {
        this.reviveDisplaySender = reviveDisplaySender;
        this.reviveDisplayRepository = reviveDisplayRepository;
    }

    public void showReviveDisplay(@NotNull GamePlayer gamePlayer, @NotNull ReviveArea area) {
        LOGGER.debug("Showing revive display for player {}", gamePlayer.id());
        ReviveDisplayEntry entry = this.reviveDisplaySender.sendDisplay(area, gamePlayer);
        this.reviveDisplayRepository.save(gamePlayer.id(), entry);
    }

    public void removeReviveDisplay(@NotNull ReviveDisplayEntry entry) {
        LOGGER.debug("Removing revive display for player {}", entry.initiator().id());

        // Remove title display
        entry.textDisplay().removeHandler().handleRemove();

        // Remove all teammate displays
        for (ReviveDisplay display : entry.teammateDisplays().values()) {
            display.removeHandler().handleRemove();
        }

        this.reviveDisplayRepository.remove(entry.initiator().id());
    }

    public void addTeammateDisplay(@NotNull ReviveDisplayEntry entry, @NotNull UUID teammateId, @NotNull ReviveDisplay display) {
        LOGGER.debug("Adding teammate display for {} to entry of {}", teammateId, entry.initiator().id());
        entry.addTeammateDisplay(teammateId, display);
    }

    public void removeTeammateDisplay(@NotNull ReviveDisplayEntry entry, @NotNull UUID teammateId) {
        LOGGER.debug("Removing teammate display for {} from entry of {}", teammateId, entry.initiator().id());
        entry.removeTeammateDisplay(teammateId);
    }
}
