package com.goneworlds.core.daemon.phase.waiting;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.*;
import com.goneworlds.core.daemon.phase.waiting.player.WaitingPlayerCheckTask;
import com.goneworlds.core.daemon.phase.waiting.player.WaitingPlayerModule;
import com.goneworlds.core.daemon.phase.waiting.teleportation.WaitingTeleportationModule;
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
 * Created by Violetow9 on 24/01/2025
 */

public class WaitingModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new WaitingTeleportationModule());
        install(new WaitingPlayerModule());

        Multibinder<PhaseObserver> phaseObserverMultibinder = Multibinder.newSetBinder(binder(), PhaseObserver.class, WaitingBinding.class);
        phaseObserverMultibinder
                .addBinding()
                .to(WaitingScoreboardObserver.class)
                .in(Singleton.class);
        phaseObserverMultibinder
                .addBinding()
                .to(AstraeusWaitingPhaseObserver.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public WaitingConfig provideWaitingPhaseConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder(), "waiting_phase.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, WaitingConfig.class);
    }

    @ProvidesIntoSet
    @Singleton
    @WaitingBinding
    public PhaseObserver provideListenerObserver(
            ListenerRegistrationService listenerRegistrationService,
            WaitingPreventionListener waitingPreventionListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(waitingPreventionListener)
        );
    }

    @ProvidesIntoSet
    @Singleton
    @WaitingBinding
    public PhaseObserver provideWaitingPhaseTimer(
            TaskService taskService,
            WaitingConfig waitingConfig,
            WaitingPlayerCheckTask waitingPlayerCheckTask
    ) {
        Timer timer = taskService.newTimer(
                waitingPlayerCheckTask,
                20,
                waitingConfig.maxWaitTimeInSeconds()
        );
        return new TimerPhaseObserver(timer);
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.WAITING)
    public PhaseObserver provideIdlingPhaseObserver(
            @WaitingBinding Set<PhaseObserver> endingPhaseObservers
    ) {
        return new CompositePhaseObserver(endingPhaseObservers);
    }
}
