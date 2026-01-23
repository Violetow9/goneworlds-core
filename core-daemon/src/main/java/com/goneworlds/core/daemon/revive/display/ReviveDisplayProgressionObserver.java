package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.revive.ReviveConfig;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.progression.ReviveProgressionObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.jetbrains.annotations.NotNull;

/**
 * Updates the revive display during progression:
 * - Updates title display with countdown
 * - Sends action bar warning to not leave the area
 */
@Singleton
public class ReviveDisplayProgressionObserver implements ReviveProgressionObserver {
    private final ReviveDisplayRepository reviveDisplayRepository;
    private final ReviveConfig reviveConfig;
    private final PlayerAdapter playerAdapter;

    @Inject
    public ReviveDisplayProgressionObserver(
            ReviveDisplayRepository reviveDisplayRepository,
            ReviveConfig reviveConfig,
            PlayerAdapter playerAdapter
    ) {
        this.reviveDisplayRepository = reviveDisplayRepository;
        this.reviveConfig = reviveConfig;
        this.playerAdapter = playerAdapter;
    }

    @Override
    public void onProgressionUpdated(@NotNull ReviveEntry reviveEntry) {
        ReviveDisplayEntry displayEntry = this.reviveDisplayRepository
                .findByPlayerId(reviveEntry.initiator().id())
                .orElse(null);

        if (displayEntry == null) {
            return;
        }

        // Update title display with progression text
        if (displayEntry.textDisplay().entity() instanceof TextDisplay titleDisplay) {
            ReviveDisplayUtil.setProgressionText(titleDisplay, reviveEntry, this.reviveConfig);
        }

        // Send action bar to the initiator
        Player player = this.playerAdapter.fromUuid(reviveEntry.initiator().id()).orElse(null);
        if (player != null) {
            player.sendActionBar(ReviveDisplayUtil.getProgressionActionBar(reviveEntry, this.reviveConfig));
        }
    }
}
