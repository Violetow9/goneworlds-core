package com.goneworlds.core.daemon.phase.running.revive.selection;

import com.goneworlds.core.daemon.phase.running.revive.AtomicReviveProgression;
import com.goneworlds.core.daemon.phase.running.revive.ReviveEntry;
import com.goneworlds.core.daemon.phase.running.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 16/02/2025
 */

public class ReviveSelectionListener implements Listener {
    private final ReviveEntryRepository reviveEntryRepository;

    @Inject
    public ReviveSelectionListener(ReviveEntryRepository reviveEntryRepository) {
        this.reviveEntryRepository = reviveEntryRepository;
    }

    @EventHandler
    public void onSelection(ReviveSelectionEvent event) {
        GamePlayer initiator = event.getInitiator();
        GamePlayer target = event.getTarget();

        ReviveEntry reviveEntry = new ReviveEntry(
                event.getArea(),
                initiator,
                target,
                new AtomicReviveProgression()
        );

        this.reviveEntryRepository.save(initiator.id(), reviveEntry);
    }
}
