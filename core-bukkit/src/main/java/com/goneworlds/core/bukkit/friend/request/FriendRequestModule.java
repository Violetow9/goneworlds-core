package com.goneworlds.core.bukkit.friend.request;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.bukkit.friend.request.accept.FriendRequestAcceptModule;
import com.goneworlds.core.bukkit.friend.request.cancel.FriendRequestCancelModule;
import com.goneworlds.core.bukkit.friend.request.decline.FriendRequestDeclineModule;
import com.goneworlds.core.bukkit.friend.request.receive.FriendRequestReceiveModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendRequestModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new FriendRequestAcceptModule());
        install(new FriendRequestCancelModule());
        install(new FriendRequestDeclineModule());
        install(new FriendRequestReceiveModule());

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("request")
                .to(FriendRequestCommandExecutor.class)
                .in(Singleton.class);
    }
}
