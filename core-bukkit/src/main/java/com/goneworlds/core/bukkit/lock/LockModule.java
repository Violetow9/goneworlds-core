package com.goneworlds.core.bukkit.lock;

import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 05/12/2025
 */

public class LockModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(InteractionLocker.class)
                .to(CaffeineInteractionLocker.class);
    }
}
