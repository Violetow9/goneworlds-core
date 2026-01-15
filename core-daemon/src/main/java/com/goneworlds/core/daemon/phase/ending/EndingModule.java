package com.goneworlds.core.daemon.phase.ending;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.*;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.multibindings.ProvidesIntoSet;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 23/06/2024
 */

@RequiredArgsConstructor
public class EndingModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        bind(EndingPreventionListener.class);
        bind(EndingLobbyTeleportationTask.class);

        Multibinder.newSetBinder(binder(), PhaseObserver.class, EndingBinding.class)
                .addBinding()
                .to(EndingPhaseObserver.class);

        if (this.environment.isProd()) {
            bind(EndingLobbyTeleporter.class).to(AstraeusEndingLobbyTeleporter.class);
        } else {
            bind(EndingLobbyTeleporter.class).toInstance(new EndingLobbyTeleporter() {
                private static final Logger LOGGER = LoggerFactory.getLogger("LoggingEndingLobbyTeleporter");

                @Override
                public void teleportPlayersToLobby(@NotNull Set<UUID> playerIds) {
                    LOGGER.info("Teleporting players to lobby: {}", playerIds);
                }
            });
        }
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
            EndingLobbyTeleportationTask endingGameTask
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
