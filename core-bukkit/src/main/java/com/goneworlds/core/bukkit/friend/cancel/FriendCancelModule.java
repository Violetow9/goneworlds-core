package com.goneworlds.core.bukkit.friend.cancel;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendCancelModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(FriendCancelStrategy.class)
                .to(AstraeusFriendCancelStrategy.class)
                .in(Singleton.class);

        bind(FriendCancelService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("cancel")
                .to(FriendCancelCommandExecutor.class)
                .in(Singleton.class);
    }
}
