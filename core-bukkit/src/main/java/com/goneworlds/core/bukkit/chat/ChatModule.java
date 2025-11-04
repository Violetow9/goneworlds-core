package com.goneworlds.core.bukkit.chat;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class ChatModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ChatBroadcaster.class)
                .in(Singleton.class);

        bind(ChatService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(ChatEventListener.class)
                .in(Singleton.class);
    }
}
