package com.goneworlds.core.daemon.phase.running.combatlogger;

import com.goneworlds.core.bukkit.scheduler.RepeatingTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.RepeatingTaskPhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

/**
 * Created by Violetow9 on 1/29/25
 */

public class CombatLoggerModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(CombatLoggerRepository.class)
                .in(Singleton.class);
        bind(CombatLoggerEntityFactory.class)
                .to(ZombieCombatLoggerEntityFactory.class)
                .in(Singleton.class);
        bind(CombatLoggerService.class)
                .to(DefaultCombatLoggerService.class)
                .in(Singleton.class);

        Multibinder<CombatLoggerExpireHandler> expireHandlerMultibinder = Multibinder.newSetBinder(
                binder(),
                CombatLoggerExpireHandler.class
        );
        expireHandlerMultibinder.addBinding()
                .to(RemoveEntityCombatLoggerExpireHandler.class)
                .in(Singleton.class);
        expireHandlerMultibinder.addBinding()
                .to(EliminationCombatLoggerExpireHandler.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), CombatLoggerDeathHandler.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                RunningBinding.class
        );
        listenerMultibinder.addBinding()
                .to(CombatLoggerDisconnectListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(CombatLoggerRejoinListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(CombatLoggerDeathListener.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public CombatLoggerConfig provideCombatTagConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder(), "combattag.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, CombatLoggerConfig.class);
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideCombatTagGamePhaseObserver(
            TaskService taskService,
            CombatLoggerConfig combatLoggerConfig,
            CombatLoggerDurationCheckerTask combatLoggerDurationCheckerTask
    ) {
        RepeatingTask task = taskService.newRepeatingTask(
                combatLoggerDurationCheckerTask,
                combatLoggerConfig.tagDurationCheckIntervalInSeconds()
        );
        return new RepeatingTaskPhaseObserver(task);
    }
}
