package com.goneworlds.core.daemon.mythicmobs;

import com.goneworlds.core.daemon.mythicmobs.condition.MythicMobsConditionModule;
import com.google.inject.AbstractModule;

public class MythicMobsModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new MythicMobsConditionModule());
    }
}
