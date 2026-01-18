package com.goneworlds.core.daemon.combatlogger;

import com.goneworlds.core.bukkit.scheduler.RepeatingTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.RepeatingTaskPhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 1/29/25
 */

public class CombatLoggerModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(CombatLoggerRepository.class);
        bind(CombatLoggerEntityFactory.class).to(ZombieCombatLoggerEntityFactory.class);
        bind(CombatLoggerService.class);

        Multibinder<CombatLoggerExpireHandler> expireHandlerMultibinder = Multibinder.newSetBinder(
                binder(),
                CombatLoggerExpireHandler.class
        );
        expireHandlerMultibinder.addBinding().to(RemoveEntityCombatLoggerExpireHandler.class);
        expireHandlerMultibinder.addBinding().to(EliminationCombatLoggerExpireHandler.class);

        Multibinder.newSetBinder(binder(), CombatLoggerDeathHandler.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                RunningBinding.class
        );
        listenerMultibinder.addBinding().to(CombatLoggerDisconnectListener.class);
        listenerMultibinder.addBinding().to(CombatLoggerRejoinListener.class);
        listenerMultibinder.addBinding().to(CombatLoggerDeathListener.class);
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideCombatTagGamePhaseObserver(
            TaskService taskService,
            PhaseConfig phaseConfig,
            CombatLoggerDurationCheckerTask combatLoggerDurationCheckerTask
    ) {
        RepeatingTask task = taskService.newRepeatingTask(
                combatLoggerDurationCheckerTask,
                phaseConfig.running().combatLogger().tagDurationCheckIntervalInSeconds()
        );
        return new RepeatingTaskPhaseObserver(task);
    }
}
