package com.goneworlds.core.bukkit.title;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 (Paquito) on 31/05/2024
 */

public class TitleModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(TitleService.class)
                .in(Singleton.class);
    }
}
