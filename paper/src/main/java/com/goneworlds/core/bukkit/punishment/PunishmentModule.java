package com.goneworlds.core.bukkit.punishment;

import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.command.Command;

/**
 * Created by Violetow9 on 12/17/25
 */

public class PunishmentModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PunishmentMessageSender.class);
        bind(PunishmentService.class);

        Multibinder.newSetBinder(binder(), Command.class)
                .addBinding()
                .to(MuteCommand.class);
    }
}
