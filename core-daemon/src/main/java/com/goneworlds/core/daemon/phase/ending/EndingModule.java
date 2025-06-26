package com.goneworlds.core.daemon.phase.ending;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.*;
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
 * Created by Violetow9 on 23/06/2024
 */

public class EndingModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(EndingPreventionListener.class)
                .in(Singleton.class);

        bind(SendToHubEndingCountdownTask.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PhaseObserver.class, EndingBinding.class)
                .addBinding()
                .to(EndingPhaseObserver.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public EndingConfig provideEndingConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder(), "ending_phase.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, EndingConfig.class);
    }

    @ProvidesIntoSet
    @Singleton
    @EndingBinding
    public PhaseObserver provideEndingPhaseObserver(
            TaskService taskService,
            EndingConfig endingConfig,
            SendToHubEndingCountdownTask endingGameTask
    ) {
        Timer timer = taskService.newTimer(
                endingGameTask,
                20,
                endingConfig.secondsBeforeTeleportationToLobbyServer()
        );
        return new TimerPhaseObserver(timer);
    }

    @ProvidesIntoSet
    @Singleton
    @EndingBinding
    public PhaseObserver provideListenerObserver(
            ListenerRegistrationService listenerRegistrationService,
            EndingPreventionListener endingPreventionListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(endingPreventionListener)
        );
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.ENDING)
    public PhaseObserver provideEndingPhaseObserver(
            @EndingBinding Set<PhaseObserver> endingPhaseObservers
    ) {
        return new CompositePhaseObserver(endingPhaseObservers);
    }
}
