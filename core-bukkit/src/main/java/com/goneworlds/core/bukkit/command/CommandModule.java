package com.goneworlds.core.bukkit.command;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.command.Command;

/**
 * Created by Violetow9 on 12/06/2024
 */

public class CommandModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Command.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(RegisterCommandsPostLoadTask.class)
                .in(Singleton.class);
    }
}
