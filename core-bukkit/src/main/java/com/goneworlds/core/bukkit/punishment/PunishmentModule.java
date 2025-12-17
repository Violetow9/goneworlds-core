package com.goneworlds.core.bukkit.punishment;

import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 12/17/25
 */

public class PunishmentModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PunishmentMessageSender.class);
    }
}
