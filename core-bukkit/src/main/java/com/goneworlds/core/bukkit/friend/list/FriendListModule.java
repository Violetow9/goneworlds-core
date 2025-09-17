package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class FriendListModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(FriendListMapper.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(FriendListEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("list")
                .to(FriendListCommandExecutor.class)
                .in(Singleton.class);
    }
}
