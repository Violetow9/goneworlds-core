package com.goneworlds.daemon.phase.running;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.daemon.phase.*;
import com.goneworlds.daemon.phase.running.border.BorderModule;
import com.goneworlds.daemon.phase.running.combatlogger.CombatLoggerModule;
import com.goneworlds.daemon.phase.running.dropout.DropOutModule;
import com.goneworlds.daemon.phase.running.eliminated.EliminatedModule;
import com.goneworlds.daemon.phase.running.elimination.EliminationCommonModule;
import com.goneworlds.daemon.phase.running.graceperiod.GracePeriodModule;
import com.goneworlds.daemon.phase.running.resource.ResourceModule;
import com.goneworlds.daemon.phase.running.revive.ReviveModule;
import com.goneworlds.daemon.phase.running.spectator.SpectatorModule;
import com.goneworlds.daemon.phase.running.win.WinCommonModule;
import com.goneworlds.daemon.phase.running.world.GameWorldModule;
import com.goneworlds.daemon.player.GamePlayerModule;
import com.goneworlds.daemon.team.TeamModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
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

public class RunningCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new WinCommonModule());
        install(new DropOutModule());
        install(new EliminatedModule());
        install(new EliminationCommonModule());
        install(new TeamModule());
        install(new GameWorldModule());
        install(new BorderModule());
        install(new CombatLoggerModule());
        install(new GamePlayerModule());
        install(new ResourceModule());
        install(new ReviveModule());
        install(new SpectatorModule());
        install(new GracePeriodModule());

        bind(BroadcastMessageRunningPhaseListener.class)
                .in(Singleton.class);
        bind(PreparePlayerRunningPhaseListener.class)
                .in(Singleton.class);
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
    public PhaseObserver provideEventGamePhaseHandler(
            ListenerRegistrationService listenerRegistrationService,
            BroadcastMessageRunningPhaseListener broadcastMessageRunningPhaseListener,
            PreparePlayerRunningPhaseListener preparePlayerRunningPhaseListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(broadcastMessageRunningPhaseListener, preparePlayerRunningPhaseListener)
        );
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.RUNNING)
    public PhaseObserver provideIdlingPhaseObserver(
            @RunningBinding Set<PhaseObserver> endingPhaseObservers
    ) {
        return new CompositePhaseObserver(endingPhaseObservers);
    }
}

