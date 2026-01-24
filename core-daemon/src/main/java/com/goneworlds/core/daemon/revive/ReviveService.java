package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.daemon.revive.execution.ReviveExecution;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

@Singleton
public class ReviveService {
    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveExecution reviveExecution;
    private final Set<ReviveObserver> reviveObservers;

    @Inject
    public ReviveService(
            ReviveEntryRepository reviveEntryRepository,
            ReviveExecution reviveExecution,
            Set<ReviveObserver> reviveObservers
    ) {
        this.reviveEntryRepository = reviveEntryRepository;
        this.reviveExecution = reviveExecution;
        this.reviveObservers = reviveObservers;
    }

    public void revive(@NotNull ReviveEntry entry) {
        this.reviveExecution.revive(entry);
        this.reviveEntryRepository.remove(entry.initiator().id());

        for (ReviveObserver observer : this.reviveObservers) {
            observer.onRevive(entry.target());
        }
    }
}
