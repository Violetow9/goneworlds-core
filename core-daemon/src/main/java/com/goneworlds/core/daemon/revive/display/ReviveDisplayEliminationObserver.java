package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.elimination.Elimination;
import com.goneworlds.core.daemon.elimination.EliminationObserver;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

/**
 * If a player is eliminated while having a revive display, remove the display.
 * If a player has a revive display and he gets a teammate is eliminated, then we must update the display accordingly.
 * <p>
 * When a player is eliminated:
 * 1. Check if the eliminated player has a revive display. If so, remove it
 * 2. Iterate through all revive displays in the repository and check if any of them have a teammate display for the eliminated player. If so, remove that teammate display.
 *
 */

@Singleton
public class ReviveDisplayEliminationObserver implements EliminationObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveDisplayEliminationObserver.class);

    private final ReviveDisplayRepository reviveDisplayRepository;
    private final ReviveDisplayService reviveDisplayService;

    @Inject
    public ReviveDisplayEliminationObserver(
            ReviveDisplayRepository reviveDisplayRepository,
            ReviveDisplayService reviveDisplayService
    ) {
        this.reviveDisplayRepository = reviveDisplayRepository;
        this.reviveDisplayService = reviveDisplayService;
    }

    @Override
    public void onElimination(@NotNull Elimination elimination) {
        GamePlayer eliminated = elimination.player();
        ReviveDisplayEntry entry = this.reviveDisplayRepository.findByPlayerId(eliminated.id()).orElse(null);

        // 1. Remove revive display for eliminated player if it exists
        if (entry != null) {
            LOGGER.debug("Removing revive displays for eliminated player {}", eliminated.id());
            this.reviveDisplayService.removeReviveDisplay(entry);
        }

        // 2. Update teammate displays to add the eliminated player as "revivable"
        for (GamePlayer teammate : elimination.team().players().except(Set.of(eliminated.id())).online().alive()) {
            entry = this.reviveDisplayRepository.findByPlayerId(teammate.id()).orElse(null);
            if (entry == null) {
                continue;
            }

            ReviveDisplay display = entry.teammateDisplays().get(eliminated);
            if (display != null) {
                LOGGER.error(
                        "Teammate display for eliminated player {} should not exist yet in teammate {}",
                        eliminated.id(),
                        teammate.id()
                );
                return;
            }

            LOGGER.debug("Adding eliminated teammate {} to revive display of teammate {}", eliminated.id(), teammate.id());
            this.reviveDisplayService.addTeammateReviveDisplay(entry, eliminated);
        }

        for (ReviveDisplayEntry otherDisplayEntry : this.reviveDisplayRepository.getAll().values()) {
            if (!otherDisplayEntry.initiator().teamId().equals(team.id())) {
                continue;
            }

            ReviveDisplay display = otherDisplayEntry.teammateDisplays().get(eliminated.id());
            if (display != null) {
                LOGGER.debug("Removing revive display for eliminated teammate {} from eliminated {}", eliminated.id(), otherDisplayEntry.initiator().id());
                this.reviveDisplayService.removeTeammateReviveDisplay(otherDisplayEntry, display);
            }
        }
    }
}
