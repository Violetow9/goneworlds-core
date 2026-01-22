package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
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

    private final TaskService taskService;
    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveEligibilityChecker reviveEligibilityChecker;
    private final ReviveProgressionService reviveProgressionService;

    public ReviveProgressionTask(
            TaskService taskService,
            ReviveEntryRepository reviveEntryRepository,
            ReviveEligibilityChecker reviveEligibilityChecker,
            ReviveProgressionService reviveProgressionService
    ) {
        this.taskService = taskService;
        this.reviveEntryRepository = reviveEntryRepository;
        this.reviveEligibilityChecker = reviveEligibilityChecker;
        this.reviveProgressionService = reviveProgressionService;
    }

    @Override
    public void run() {
        this.taskService.newSyncTask(() -> {
            for (ReviveEntry reviveEntry : new ArrayList<>(this.reviveEntryRepository.getAll())) {
                if (!this.reviveEligibilityChecker.canRevive(reviveEntry)) {
                    LOGGER.info("Revive entry {} is no longer eligible", reviveEntry);
                    this.reviveProgressionService.stopProgression(reviveEntry);
                    continue;
                }

                LOGGER.info("Handling progression for revive entry {}", reviveEntry);
                this.reviveProgressionService.handleProgression(reviveEntry);
            }
        }).execute();
    }
}
