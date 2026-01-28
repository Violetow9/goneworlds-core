package com.goneworlds.core.bukkit.scheduler;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 14/07/2024
 */

public class TaskModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(TaskService.class).to(BukkitTaskService.class).in(Singleton.class);
    }
}
