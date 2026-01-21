package com.goneworlds.core.daemon.revive.eligibility;

import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class SingleEntryReviveEligibilityChecker implements ReviveEligibilityChecker {
    private static final Logger LOGGER = LoggerFactory.getLogger(SingleEntryReviveEligibilityChecker.class);

    private final ReviveEntryRepository reviveEntryRepository;

    @Inject
    public SingleEntryReviveEligibilityChecker(ReviveEntryRepository reviveEntryRepository) {
        this.reviveEntryRepository = reviveEntryRepository;
    }

    @Override
    public boolean canRevive(@NotNull ReviveEntry entry) {
        for (ReviveEntry otherEntry : this.reviveEntryRepository.getAll()) {
            if (entry.equals(otherEntry)) {
                continue;
            }
            if (otherEntry.target().id().equals(entry.target().id())) {
                LOGGER.info("Player {} is already being revived by {}", entry.target().id(), entry.initiator().id());
                return false;
            }
        }
        return true;
    }
}
