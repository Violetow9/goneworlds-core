package com.goneworlds.core.agora.chat;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class ChatCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ChatFormatter.class).in(Singleton.class);
        bind(ChatService.class).to(DefaultChatService.class).in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder.addBinding().to(ChatEventListener.class).in(Singleton.class);
    }
}
