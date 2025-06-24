package com.goneworlds.core.daemon.phase.running.revive.display;

import com.goneworlds.core.daemon.phase.running.revive.AtomicReviveProgression;
import com.goneworlds.core.daemon.phase.running.revive.ReviveEntry;
import com.goneworlds.core.daemon.phase.running.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.phase.running.revive.area.ReviveArea;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 19/02/2025
 */

@RequiredArgsConstructor
public class ReviveDisplaySelectionClickHandler implements ReviveDisplayClickHandler {
    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveArea area;
    private final GamePlayer target;
    private final ReviveDisplayRemoveHandler removeHandler;

    @Override
    public void handleClick(@NotNull GamePlayer initiator) {
        ReviveEntry reviveEntry = new ReviveEntry(
                this.area,
                initiator,
                this.target,
                new AtomicReviveProgression()
        );

        this.reviveEntryRepository.save(initiator.id(), reviveEntry);
        this.removeHandler.handleRemove();
    }
}
