package com.goneworlds.core.bukkit.command;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.command.Command;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

/**
 * Created by Violetow9 (Paquito) on 01/04/2024
 */

@Singleton
public class RegisterCommandsPostLoadTask implements PostLoadTask {
    private static final Logger LOGGER = LoggerFactory.getLogger(RegisterCommandsPostLoadTask.class);

    private final Plugin plugin;
    private final Set<Command> commands;

    @Inject
    public RegisterCommandsPostLoadTask(
            Plugin plugin,
            Set<Command> commands
    ) {
        this.plugin = plugin;
        this.commands = commands;
    }

    @Override
    public void run() {
        LOGGER.info("Registering {} commands", this.commands.size());
        for (Command command : this.commands) {
            LOGGER.info("Registering command: {}", command.getName());
            this.plugin.getServer().getCommandMap().register(command.getName(), command);
        }
    }
}
