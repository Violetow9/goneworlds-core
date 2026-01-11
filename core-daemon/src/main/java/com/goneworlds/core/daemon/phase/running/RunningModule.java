package com.goneworlds.core.daemon.phase.running;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.*;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Set;

/**
 * Created by Violetow9 on 22/06/2024
 */

public class RunningModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder<PhaseObserver> phaseObserverMultibinder = Multibinder.newSetBinder(
                binder(), PhaseObserver.class, RunningBinding.class
        );
        phaseObserverMultibinder
                .addBinding()
                .to(BroadcastMessageRunningPhaseObserver.class);
        phaseObserverMultibinder
                .addBinding()
                .to(PreparePlayerRunningPhaseObserver.class);
    }

    @Provides
    @Singleton
    public RunningConfig provideRunningPhaseConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder(), "running_phase.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, RunningConfig.class);
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideEventListenerPhaseObserver(
            ListenerRegistrationService listenerRegistrationService,
            @RunningBinding Set<Listener> listeners
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                new ArrayList<>(listeners)
        );
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.RUNNING)
    public PhaseObserver provideRunningPhaseObserver(
            @RunningBinding Set<PhaseObserver> runningPhaseObservers
    ) {
        return new CompositePhaseObserver(runningPhaseObservers);
    }
}

