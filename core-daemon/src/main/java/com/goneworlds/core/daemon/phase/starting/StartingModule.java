package com.goneworlds.core.daemon.phase.starting;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.*;
import com.goneworlds.core.daemon.phase.starting.bossbar.StartingBossbarCountdownHandler;
import com.goneworlds.core.daemon.phase.starting.bossbar.StartingBossbarModule;
import com.goneworlds.core.daemon.phase.starting.countdown.StartingCountdownHandler;
import com.goneworlds.core.daemon.phase.starting.countdown.StartingCountdownTask;
import com.goneworlds.core.daemon.phase.starting.countdown.TitleStartingCountdownHandler;
import com.goneworlds.core.daemon.phase.starting.map.LobbyMapModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;
import java.util.Set;

/**
 * Created by Violetow9 on 22/06/2024
 */

public class StartingModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new StartingBossbarModule());
        install(new LobbyMapModule());

        Multibinder<StartingCountdownHandler> startingCountdownHandlerMultibinder = Multibinder.newSetBinder(
                binder(),
                StartingCountdownHandler.class
        );
        startingCountdownHandlerMultibinder.addBinding()
                .to(StartingBossbarCountdownHandler.class)
                .in(Singleton.class);
        startingCountdownHandlerMultibinder.addBinding()
                .to(TitleStartingCountdownHandler.class)
                .in(Singleton.class);

        bind(StartingCountdownTask.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PhaseObserver.class, StartingBinding.class)
                .addBinding()
                .to(TeamSpawnStartingPhaseObserver.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public StartingConfig provideStartingPhaseConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder(), "starting_phase.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, StartingConfig.class);
    }

    @ProvidesIntoSet
    @Singleton
    @StartingBinding
    public PhaseObserver provideTimerObserver(
            TaskService taskService,
            StartingConfig startingConfig,
            StartingCountdownTask startingCountdownTask
    ) {
        Timer timer = taskService.newTimer(
                startingCountdownTask,
                20,
                startingConfig.secondsBeforeStart()
        );
        return new TimerPhaseObserver(timer);
    }

    @ProvidesIntoSet
    @Singleton
    @StartingBinding
    public PhaseObserver provideListenerObserver(
            ListenerRegistrationService listenerRegistrationService,
            StartingPreventionListener startingPreventionListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(startingPreventionListener)
        );
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.STARTING)
    public PhaseObserver provideIdlingPhaseObserver(
            @StartingBinding Set<PhaseObserver> endingPhaseObservers
    ) {
        return new CompositePhaseObserver(endingPhaseObservers);
    }
}

