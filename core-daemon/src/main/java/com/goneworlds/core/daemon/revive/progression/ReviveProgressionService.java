package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.daemon.revive.ReviveConfig;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.ReviveService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveProgressionService {
    private final ReviveConfig reviveConfig;
    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveService reviveService;

    @Inject
    public ReviveProgressionService(
            ReviveConfig reviveConfig,
            ReviveEntryRepository reviveEntryRepository,
            ReviveService reviveService
    ) {
        this.reviveConfig = reviveConfig;
        this.reviveEntryRepository = reviveEntryRepository;
        this.reviveService = reviveService;
    }

    public void stopProgression(@NotNull ReviveEntry entry) {
        this.reviveEntryRepository.remove(entry.initiator().id());
    }

    public void checkProgression(@NotNull ReviveEntry reviveEntry) {
        boolean shouldRevive = reviveEntry.progression().incrementAndGet() == this.reviveConfig.requiredTicksToRevive();
        if (!shouldRevive) {
            return;
        }
        this.reviveService.revive(reviveEntry);
    }
}
