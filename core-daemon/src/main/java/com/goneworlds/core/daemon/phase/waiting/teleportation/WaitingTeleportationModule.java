package com.goneworlds.core.daemon.phase.waiting.teleportation;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.phase.starting.map.LobbyMap;
import com.goneworlds.core.daemon.phase.waiting.WaitingBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 4/29/25
 */

public class WaitingTeleportationModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(WaitingTeleportationRepository.class)
                .in(Singleton.class);
        bind(WaitingTeleportationService.class)
                .in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                WaitingBinding.class
        );
        listenerMultibinder.addBinding()
                .to(WaitingTeleportationListener.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public WaitingTeleporter provideWaitingPhasePlayerTeleporter(
            PlayerAdapter playerAdapter,
            LobbyMap lobbyMap
    ) {
        return new RetryableWaitingTeleporter(
                new BukkitWaitingTeleporter(
                        playerAdapter,
                        lobbyMap
                ),
                3
        );
    }
}
