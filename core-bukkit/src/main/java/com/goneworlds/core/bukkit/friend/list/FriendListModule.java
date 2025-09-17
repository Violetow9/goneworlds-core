package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class FriendListModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(FriendListMapper.class)
                .in(Singleton.class);

        bind(FriendListStrategy.class)
                .to(AstraeusFriendListStrategy.class)
                .in(Singleton.class);

        bind(FriendListService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("list")
                .to(FriendListCommandExecutor.class)
                .in(Singleton.class);
    }
}
