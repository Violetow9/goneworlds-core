package com.goneworlds.core.bukkit.friend.add;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.common.CoreEnvironment;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.MapBinder;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 1/14/25
 */

@RequiredArgsConstructor
public class FriendAddModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        bind(FriendAddService.class);
        
        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("add")
                .to(FriendAddCommandExecutor.class);

        switch (this.environment) {
            case PROD -> {
                bind(FriendAddStrategy.class).to(AstraeusFriendAddStrategy.class);
            }
            case DEV -> {
                bind(FriendAddStrategy.class).toInstance((player, targetName) -> {
                });
            }
        }


    }
}
