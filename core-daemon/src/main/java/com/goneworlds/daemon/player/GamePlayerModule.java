package com.goneworlds.daemon.player;

import com.goneworlds.daemon.player.position.BukkitGamePlayerPositionProvider;
import com.goneworlds.daemon.player.position.GamePlayerPositionProvider;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 28/03/2025
 */

public class GamePlayerModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GamePlayerFactory.class)
                .in(Singleton.class);
        bind(GamePlayerService.class)
                .in(Singleton.class);

        bind(GamePlayerPositionProvider.class)
                .to(BukkitGamePlayerPositionProvider.class)
                .in(Singleton.class);
    }
}
