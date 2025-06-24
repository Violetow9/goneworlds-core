package com.goneworlds.core.daemon.phase.running.combatlogger;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

/**
 * Created by Violetow9 on 1/29/25
 */

public class CombatLoggerDurationCheckerTask implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(CombatLoggerDurationCheckerTask.class);

    private final TaskService taskService;
    private final CombatLoggerRepository combatLoggerRepository;
    private final Set<CombatLoggerExpireHandler> combatLoggerExpireHandlers;

    @Inject
    public CombatLoggerDurationCheckerTask(
            TaskService taskService,
            CombatLoggerRepository combatLoggerRepository,
            Set<CombatLoggerExpireHandler> combatLoggerExpireHandlers
    ) {
        this.taskService = taskService;
        this.combatLoggerRepository = combatLoggerRepository;
        this.combatLoggerExpireHandlers = combatLoggerExpireHandlers;
    }

    @Override
    public void run() {
        long currentTime = System.currentTimeMillis();
        for (CombatLogger combatLogger : this.combatLoggerRepository.getAllTags()) {
            boolean isExpired = currentTime >= combatLogger.expirationTime();
            if (!isExpired) {
                continue;
            }
            LOGGER.info("Combat tag expired for player {}", combatLogger.player().id());
            this.combatLoggerRepository.remove(combatLogger.player().id());

            this.taskService.newSyncTask(() -> {
                this.combatLoggerExpireHandlers.forEach(handler -> handler.handleExpiration(combatLogger));
                combatLogger.entity().remove();
            }).execute();
        }
    }
}
