package com.goneworlds.core.daemon.phase.waiting.teleportation;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.map.lobby.LobbyMap;
import com.goneworlds.core.daemon.phase.waiting.WaitingBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 4/29/25
 */

public class WaitingTeleportationModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(WaitingTeleportationRepository.class);
        bind(WaitingTeleportationService.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                WaitingBinding.class
        );
        listenerMultibinder.addBinding().to(WaitingTeleportationListener.class);
    }

    @Provides
    @Singleton
    public WaitingTeleporter provideWaitingPhasePlayerTeleporter(
            Plugin plugin,
            PlayerAdapter playerAdapter,
            LobbyMap lobbyMap
    ) {
        return new RetryableWaitingTeleporter(
                new BukkitWaitingTeleporter(
                        plugin,
                        playerAdapter,
                        lobbyMap
                ),
                3
        );
    }
}
