package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.common.CoreEnvironment;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 14/09/2025
 */

@RequiredArgsConstructor
public class FriendListModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        bind(FriendListMapper.class);
        bind(FriendListService.class);

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("list")
                .to(FriendListCommandExecutor.class)
                .in(Singleton.class);

        if (this.environment.isProd()) {
            bind(FriendListStrategy.class).to(AstraeusFriendListStrategy.class);
        } else {
            bind(FriendListStrategy.class).toInstance(playerId ->
                    CompletableFuture.completedFuture(new FriendList(new HashMap<>()))
            );
        }
    }
}
