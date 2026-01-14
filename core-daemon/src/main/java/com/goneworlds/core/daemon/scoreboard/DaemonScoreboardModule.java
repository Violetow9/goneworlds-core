package com.goneworlds.core.daemon.scoreboard;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 30/01/2025
 */

public class DaemonScoreboardModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(SetupScoreboardTask.class);
    }
}
