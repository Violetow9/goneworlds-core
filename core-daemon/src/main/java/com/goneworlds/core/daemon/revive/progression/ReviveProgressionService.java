package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.ReviveService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

@Singleton
public class ReviveProgressionService {
    private final PhaseConfig phaseConfig;
    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveService reviveService;
    private final Set<ReviveProgressionObserver> progressionObservers;

    @Inject
    public ReviveProgressionService(
            PhaseConfig phaseConfig,
            ReviveEntryRepository reviveEntryRepository,
            ReviveService reviveService,
            Set<ReviveProgressionObserver> progressionObservers
    ) {
        this.phaseConfig = phaseConfig;
        this.reviveEntryRepository = reviveEntryRepository;
        this.reviveService = reviveService;
        this.progressionObservers = progressionObservers;
    }

    public void stopProgression(@NotNull ReviveEntry entry) {
        this.reviveEntryRepository.remove(entry.initiator().id());

        for (ReviveProgressionObserver observer : this.progressionObservers) {
            observer.onProgressionStopped(entry);
        }
    }

    public void handleProgression(@NotNull ReviveEntry reviveEntry) {
        int newProgressionValue = reviveEntry.progression().incrementAndGet();

        for (ReviveProgressionObserver observer : this.progressionObservers) {
            observer.onProgressionUpdated(reviveEntry);
        }

        boolean shouldRevive = newProgressionValue == this.phaseConfig.running().revive().requiredTicksToRevive();
        if (!shouldRevive) {
            return;
        }
        this.reviveService.revive(reviveEntry);
    }
}
