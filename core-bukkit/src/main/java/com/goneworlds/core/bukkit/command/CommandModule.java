package com.goneworlds.core.bukkit.command;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.command.Command;

/**
 * Created by Violetow9 on 12/06/2024
 */

public class CommandModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Command.class);

        Multibinder<PostLoadTask> postLoadTaskMultibinder = Multibinder.newSetBinder(binder(), PostLoadTask.class);
        postLoadTaskMultibinder.addBinding().to(RegisterCommandsPostLoadTask.class).asEagerSingleton();
    }
}
