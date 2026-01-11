package com.goneworlds.agora.tablist;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.command.Command;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 11/01/2026
 */

public class TablistModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(TablistService.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(TablistRolePopulateTask.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(TablistEventListener.class);

        Multibinder.newSetBinder(binder(), Command.class)
                .addBinding()
                .to(TablistCommand.class);
    }
}
