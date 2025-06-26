package com.goneworlds.core.bukkit.player;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PlayerAdapter.class)
                .in(Singleton.class);
    }
}
