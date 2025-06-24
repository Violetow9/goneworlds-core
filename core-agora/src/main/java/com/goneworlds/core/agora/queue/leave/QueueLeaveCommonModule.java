package com.goneworlds.core.agora.queue.leave;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueLeaveCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(QueueLeaveService.class)
                .in(Singleton.class);

        bind(QueueLeaveHotbarButtonAdapter.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(QueueLeaveEventListener.class)
                .in(Singleton.class);
    }
}
