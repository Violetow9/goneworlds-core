package com.goneworlds.core.daemon.team;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.command.Command;

/**
 * Created by Violetow9 on 06/06/2024
 */

public class TeamModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(TeamSpawnRepository.class)
                .to(InMemoryTeamSpawnRepository.class)
                .in(Singleton.class);
        bind(TeamRepository.class)
                .to(InMemoryTeamRepository.class)
                .in(Singleton.class);
        bind(TeamService.class)
                .in(Singleton.class);

        Multibinder<Command> commandMultibinder = Multibinder.newSetBinder(
                binder(),
                Command.class
        );
        commandMultibinder.addBinding()
                .to(TeamCommand.class)
                .in(Singleton.class);
    }
}
