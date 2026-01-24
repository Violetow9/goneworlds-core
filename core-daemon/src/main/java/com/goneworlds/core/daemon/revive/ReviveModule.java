package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.kit.KitDistributionService;
import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.passive.PassiveService;
import com.goneworlds.core.daemon.phase.PhaseListenerObserver;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.revive.area.ReviveAreaModule;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.goneworlds.core.daemon.revive.eligibility.AliveReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.eligibility.CompositeReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.eligibility.OnlineReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.eligibility.ReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.entity.ReviveEntityModule;
import com.goneworlds.core.daemon.revive.execution.*;
import com.goneworlds.core.daemon.revive.menu.ReviveMenuAreaObserver;
import com.goneworlds.core.daemon.revive.menu.ReviveMenuReviveObserver;
import com.goneworlds.core.daemon.revive.progression.ReviveProgressionModule;
import com.goneworlds.core.daemon.revive.progression.ReviveProgressionTask;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.plugin.Plugin;

import java.util.List;

/**
 * Created by Violetow9 on 2/5/25
 */

public class ReviveModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new ReviveAreaModule());
        install(new ReviveEntityModule());
        //install(new ReviveDisplayModule());
        install(new ReviveProgressionModule());

        bind(ReviveProgressionTask.class);
        bind(RevivedPlayerRepository.class);

        Multibinder.newSetBinder(binder(), ReviveAreaObserver.class)
                .addBinding()
                .to(ReviveMenuAreaObserver.class);

        Multibinder.newSetBinder(binder(), ReviveObserver.class)
                .addBinding()
                .to(ReviveMenuReviveObserver.class);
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
            Plugin plugin,
            PlayerAdapter playerAdapter,
            GameMap gameMap,
            EliminatedService eliminatedService,
            KitDistributionService kitDistributionService,
            PassiveService passiveService,
            RevivedPlayerRepository revivedPlayerRepository
    ) {
        return new CompositeReviveExecution(List.of(
                new PrepareTargetReviveExecution(playerAdapter, eliminatedService),
                new HealTargetReviveExecution(playerAdapter),
                new EquipTargetReviveExecution(playerAdapter, kitDistributionService, passiveService),
                new TeleportTargetReviveExecution(plugin, playerAdapter, gameMap, revivedPlayerRepository),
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
}
