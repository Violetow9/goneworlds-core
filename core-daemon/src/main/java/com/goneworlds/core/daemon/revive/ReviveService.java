package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.daemon.revive.execution.ReviveExecution;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveService {
    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveExecution reviveExecution;

    @Inject
    public ReviveService(ReviveEntryRepository reviveEntryRepository, ReviveExecution reviveExecution) {
        this.reviveEntryRepository = reviveEntryRepository;
        this.reviveExecution = reviveExecution;
    }

    public void revive(@NotNull ReviveEntry entry) {
        this.reviveExecution.revive(entry);
        this.reviveEntryRepository.remove(entry.initiator().id());
    }
}
