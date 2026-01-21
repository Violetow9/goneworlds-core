package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.daemon.revive.ReviveConfig;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.ReviveService;
import com.goneworlds.core.daemon.revive.eligibility.ReviveEligibilityChecker;
import com.google.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

/**
 * Created by Violetow9 on 2/18/25
 */

@Singleton
public class ReviveProgressionTask implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveProgressionTask.class);

    private final ReviveConfig reviveConfig;
    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveEligibilityChecker reviveEligibilityChecker;
    private final ReviveService reviveService;
    private final ReviveProgressionService reviveProgressionService;

    public ReviveProgressionTask(
            ReviveConfig reviveConfig,
            ReviveEntryRepository reviveEntryRepository,
            ReviveEligibilityChecker reviveEligibilityChecker,
            ReviveService reviveService,
            ReviveProgressionService reviveProgressionService
    ) {
        this.reviveConfig = reviveConfig;
        this.reviveEntryRepository = reviveEntryRepository;
        this.reviveEligibilityChecker = reviveEligibilityChecker;
        this.reviveService = reviveService;
        this.reviveProgressionService = reviveProgressionService;
    }

    @Override
    public void run() {
        for (ReviveEntry reviveEntry : new ArrayList<>(this.reviveEntryRepository.getAll())) {
            if (!this.reviveEligibilityChecker.canRevive(reviveEntry)) {
                LOGGER.info("Revive entry {} is no longer eligible", reviveEntry);
                this.reviveProgressionService.stopProgression(reviveEntry);
                continue;
            }

            if (reviveEntry.progression().incrementAndGet() == this.reviveConfig.requiredTicksToRevive()) {
                LOGGER.info("Revive progression of entry {} is over, trying to revive", reviveEntry);
                this.reviveService.revive(reviveEntry);
            }
        }
    }
}
