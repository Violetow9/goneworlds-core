package com.goneworlds.core.daemon.phase.running.combatlogger;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 16/02/2025
 */

public class DefaultCombatLoggerService implements CombatLoggerService {
    private final CombatLoggerConfig combatLoggerConfig;
    private final CombatLoggerRepository combatLoggerRepository;
    private final CombatLoggerEntityFactory combatLoggerEntityFactory;

    @Inject
    public DefaultCombatLoggerService(
            CombatLoggerConfig combatLoggerConfig,
            CombatLoggerRepository combatLoggerRepository,
            CombatLoggerEntityFactory combatLoggerEntityFactory
    ) {
        this.combatLoggerConfig = combatLoggerConfig;
        this.combatLoggerRepository = combatLoggerRepository;
        this.combatLoggerEntityFactory = combatLoggerEntityFactory;
    }

    @Override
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
                System.currentTimeMillis() + (this.combatLoggerConfig.tagDurationInSeconds() * 1000)
        );
        this.combatLoggerRepository.add(gamePlayer.id(), combatLogger);
    }

    @Override
    public void removeCombatLogger(@NotNull CombatLoggerRestorer combatLoggerRestorer, @NotNull CombatLogger combatLogger) {
        combatLoggerRestorer.restore(combatLogger);
        combatLogger.entity().remove();
        this.combatLoggerRepository.remove(combatLogger.player().id());
    }
}
