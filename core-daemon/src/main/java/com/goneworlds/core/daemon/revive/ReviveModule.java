package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.RepeatingTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.kit.KitDistributionService;
import com.goneworlds.core.daemon.passive.PassiveService;
import com.goneworlds.core.daemon.phase.PhaseListenerObserver;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.RepeatingTaskPhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.revive.area.ReviveAreaModule;
import com.goneworlds.core.daemon.revive.display.ReviveDisplayModule;
import com.goneworlds.core.daemon.revive.eligibility.AliveReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.eligibility.CompositeReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.eligibility.OnlineReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.eligibility.ReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.execution.*;
import com.goneworlds.core.daemon.revive.progression.ReviveProgressionModule;
import com.goneworlds.core.daemon.revive.progression.ReviveProgressionTask;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/**
 * Created by Violetow9 on 2/5/25
 */

public class ReviveModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new ReviveAreaModule());
        install(new ReviveDisplayModule());
        install(new ReviveProgressionModule());

        bind(ReviveProgressionTask.class);
        bind(RevivedPlayerRepository.class);
    }

    @Provides
    @Singleton
    public ReviveConfig provideReviveConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws IOException {
        File file = new File(plugin.getDataFolder(), "revive.json");
        try (FileReader fileReader = new FileReader(file)) {
            return gsonSerializationService.fromReader(fileReader, ReviveConfig.class);
        }
    }

    @Provides
    @Singleton
    public ReviveEligibilityChecker provideReviveEligibilityChecker(
            PlayerAdapter playerAdapter,
            EliminatedService eliminatedService
    ) {
        return new CompositeReviveEligibilityChecker(List.of(
                new OnlineReviveEligibilityChecker(playerAdapter),
                new AliveReviveEligibilityChecker(eliminatedService)
        ));
    }

    @Provides
    @Singleton
    public ReviveExecution provideReviveExecution(
            PlayerAdapter playerAdapter,
            EliminatedService eliminatedService,
            KitDistributionService kitDistributionService,
            PassiveService passiveService,
            RevivedPlayerRepository revivedPlayerRepository,
            ReviveService reviveService
    ) {
        return new CompositeReviveExecution(List.of(
                new PrepareTargetReviveExecution(playerAdapter, eliminatedService),
                new HealTargetReviveExecution(playerAdapter),
                new EquipTargetReviveExecution(playerAdapter, kitDistributionService, passiveService),
                new TeleportTargetReviveExecution(playerAdapter, revivedPlayerRepository),
                new EffectTargetReviveExecution(playerAdapter)
        ));
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideReviveFallDamageListener(
            ListenerRegistrationService listenerRegistrationService,
            ReviveFallDamageListener reviveFallDamageListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(reviveFallDamageListener)
        );
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideReviveProgressionTask(
            TaskService taskService,
            ReviveConfig reviveConfig,
            ReviveProgressionTask reviveProgressionTask
    ) {
        RepeatingTask task = taskService.newRepeatingTask(
                reviveProgressionTask,
                reviveConfig.tickInterval()
        );
        return new RepeatingTaskPhaseObserver(task);
    }
}
