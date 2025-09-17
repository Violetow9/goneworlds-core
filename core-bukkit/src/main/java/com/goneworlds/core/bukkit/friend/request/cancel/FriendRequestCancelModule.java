package com.goneworlds.core.bukkit.friend.request.cancel;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendRequestCancelModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(FriendRequestCancelEventListener.class)
                .in(Singleton.class);
    }
}
