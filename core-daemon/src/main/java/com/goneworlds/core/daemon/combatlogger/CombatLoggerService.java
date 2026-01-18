package com.goneworlds.core.daemon.combatlogger;

import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 15/02/2025
 */

@Singleton
public class CombatLoggerService {
    private final PhaseConfig phaseConfig;
    private final CombatLoggerRepository combatLoggerRepository;
    private final CombatLoggerEntityFactory combatLoggerEntityFactory;

    @Inject
    public CombatLoggerService(
            PhaseConfig phaseConfig,
            CombatLoggerRepository combatLoggerRepository,
            CombatLoggerEntityFactory combatLoggerEntityFactory
    ) {
        this.phaseConfig = phaseConfig;
        this.combatLoggerRepository = combatLoggerRepository;
        this.combatLoggerEntityFactory = combatLoggerEntityFactory;
    }

    public void createCombatLogger(@NotNull CombatLoggerSource source, @NotNull GamePlayer gamePlayer) {
        CombatLoggerData combatLoggerData = new CombatLoggerData(
                source.getInventoryContents(),
                source.getMainHandItem(),
                source.getOffHandItem(),
                source.getHeldItemSlot()
        );
        CombatLoggerEntity combatLoggerEntity = this.combatLoggerEntityFactory.createCombatLoggerEntity(source);
        CombatLogger combatLogger = new CombatLogger(
                gamePlayer,
                combatLoggerData,
                combatLoggerEntity,
                System.currentTimeMillis() + (this.phaseConfig.running().combatLogger().tagDurationInSeconds() * 1000L)
        );
        this.combatLoggerRepository.add(gamePlayer.id(), combatLogger);
    }

    public void removeCombatLogger(@NotNull CombatLoggerRestorer combatLoggerRestorer, @NotNull CombatLogger combatLogger) {
        combatLoggerRestorer.restore(combatLogger);
        combatLogger.entity().remove();
        this.combatLoggerRepository.remove(combatLogger.player().id());
    }
}
