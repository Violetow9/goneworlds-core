package com.goneworlds.core.bukkit.listener;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 13/06/2024
 */

public class ListenerRegistrationModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class);

        bind(ListenerRegistrationService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(RegisterEventListenersTask.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public ListenerRegistrationStrategy listenerRegistrationStrategy(
            Plugin plugin
    ) {
        return new LoggingRegistrationStrategy(new BukkitListenerRegistrationStrategy(plugin));
    }
}
