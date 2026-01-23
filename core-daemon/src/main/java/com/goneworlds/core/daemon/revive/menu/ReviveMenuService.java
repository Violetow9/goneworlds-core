package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.progression.ReviveProgression;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveMenuService {
    private final ReviveMenuEntryRepository reviveMenuEntryRepository;

    @Inject
    public ReviveMenuService(ReviveMenuEntryRepository reviveMenuEntryRepository) {
        this.reviveMenuEntryRepository = reviveMenuEntryRepository;
    }

    public void openMenu(@NotNull GamePlayer initiator) {

    }

    public void selectTeammate(@NotNull ReviveMenuEntry menuEntry, @NotNull GamePlayer teammate) {
        ReviveEntry reviveEntry = new ReviveEntry(
                reviveArea,
                initiator,
                this.teammate,
                new ReviveProgression()
        );
        reviveEntryRepository.save(initiator.id(), reviveEntry);
    }
}
