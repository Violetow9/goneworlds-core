package com.goneworlds.core.daemon;

import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.goneworlds.core.bukkit.CoreBukkitModule;
import com.goneworlds.core.bukkit.message.MessageBroadcaster;
import com.goneworlds.core.bukkit.message.ServerMessageBroadcaster;
import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.daemon.ability.AbilityModule;
import com.goneworlds.core.daemon.border.BorderModule;
import com.goneworlds.core.daemon.cancel.CancelCommonModule;
import com.goneworlds.core.daemon.cancel.CancelProductionModule;
import com.goneworlds.core.daemon.combatlogger.CombatLoggerModule;
import com.goneworlds.core.daemon.dropout.DropOutModule;
import com.goneworlds.core.daemon.eliminated.EliminatedModule;
import com.goneworlds.core.daemon.elimination.EliminationModule;
import com.goneworlds.core.daemon.graceperiod.GracePeriodModule;
import com.goneworlds.core.daemon.hero.HeroModule;
import com.goneworlds.core.daemon.heroes.HeroesModule;
import com.goneworlds.core.daemon.kit.KitModule;
import com.goneworlds.core.daemon.mythicmobs.MythicMobsModule;
import com.goneworlds.core.daemon.phase.PhaseModule;
import com.goneworlds.core.daemon.phase.running.world.GameWorldModule;
import com.goneworlds.core.daemon.player.GamePlayerModule;
import com.goneworlds.core.daemon.rabbit.DaemonRabbitModule;
import com.goneworlds.core.daemon.resource.ResourceModule;
import com.goneworlds.core.daemon.revive.ReviveModule;
import com.goneworlds.core.daemon.scoreboard.DaemonScoreboardModule;
import com.goneworlds.core.daemon.spectator.SpectatorModule;
import com.goneworlds.core.daemon.team.TeamModule;
import com.goneworlds.core.daemon.win.WinModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import lombok.RequiredArgsConstructor;
import org.bukkit.Server;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class DaemonModule extends AbstractModule {
    private final CoreEnvironment environment;
    private final Plugin plugin;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreBukkitModule(this.environment, this.plugin));

        // Game Modules
        install(new WinModule());
        install(new DropOutModule());
        install(new EliminatedModule());
        install(new EliminationModule());
        install(new TeamModule());
        install(new GameWorldModule());
        install(new BorderModule());
        install(new CombatLoggerModule());
        install(new GamePlayerModule());
        install(new ResourceModule());
        install(new ReviveModule());
        install(new SpectatorModule());
        install(new GracePeriodModule());
        install(new PhaseModule(this.environment));
        install(new DaemonScoreboardModule());
        install(new CancelCommonModule());
        install(new HeroModule());
        install(new KitModule());
        install(new AbilityModule());
        install(new HeroesModule());
        install(new MythicMobsModule());

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(DaemonGeneralListener.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(DaemonLoadTask.class)
                .in(Singleton.class);

        switch (this.environment) {
            case PROD -> {
                install(new DaemonRabbitModule());

                install(new CancelProductionModule());
            }
            case DEV -> {
                install(new CancelProductionModule());
            }
        }
    }

    @Provides
    @Singleton
    public MessageBroadcaster provideMessageBroadcaster(
            Server server
    ) {
        return new ServerMessageBroadcaster(server);
    }

    @Provides
    @Singleton
    public ProtocolManager provideProtocolManager() {
        return ProtocolLibrary.getProtocolManager();
    }
}
