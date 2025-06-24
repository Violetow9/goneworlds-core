package com.goneworlds.core.bukkit.item;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/16/24
 */

public class ItemModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ItemService.class).in(Singleton.class);
    }
}
