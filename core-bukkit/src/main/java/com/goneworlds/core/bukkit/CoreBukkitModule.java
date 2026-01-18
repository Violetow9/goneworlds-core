package com.goneworlds.core.bukkit;

import com.goneworlds.core.bukkit.chat.ChatModule;
import com.goneworlds.core.bukkit.command.CommandModule;
import com.goneworlds.core.bukkit.friend.FriendModule;
import com.goneworlds.core.bukkit.group.GroupModule;
import com.goneworlds.core.bukkit.hotbar.HotbarModule;
import com.goneworlds.core.bukkit.item.ItemModule;
import com.goneworlds.core.bukkit.listener.ListenerRegistrationModule;
import com.goneworlds.core.bukkit.lock.LockModule;
import com.goneworlds.core.bukkit.menu.MenuModule;
import com.goneworlds.core.bukkit.player.PlayerModule;
import com.goneworlds.core.bukkit.punishment.PunishmentModule;
import com.goneworlds.core.bukkit.scheduler.TaskModule;
import com.goneworlds.core.bukkit.scoreboard.ScoreboardModule;
import com.goneworlds.core.bukkit.title.TitleModule;
import com.goneworlds.core.bukkit.translation.TranslationModule;
import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.core.common.CoreModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.core.config.Configurator;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.scheduler.BukkitScheduler;

/**
 * Created by Violetow9 on 27/01/2025
 */

@RequiredArgsConstructor
public class CoreBukkitModule extends AbstractModule {
    private final CoreEnvironment environment;
    private final Plugin plugin;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreModule(this.environment));

        // Bukkit modules
        install(new TaskModule());
        install(new LockModule());
        install(new PlayerModule(this.environment));
        install(new PunishmentModule());
        install(new ChatModule());
        install(new TranslationModule(this.environment));
        install(new ListenerRegistrationModule());
        install(new ItemModule());
        install(new HotbarModule());
        install(new CommandModule());
        install(new MenuModule());
        install(new TitleModule());
        install(new ScoreboardModule());

        switch (this.environment) {
            case PROD -> {
                Configurator.setLevel("com.goneworlds", Level.INFO);
                install(new FriendModule(this.environment));
                install(new GroupModule());
            }
            case DEV -> {
                Configurator.setLevel("com.goneworlds", Level.DEBUG);
            }
        }
    }

    @Provides
    @Singleton
    public Plugin providePlugin() {
        return this.plugin;
    }

    @Provides
    @Singleton
    public Server provideServer(Plugin plugin) {
        return plugin.getServer();
    }

    @Provides
    @Singleton
    public PluginManager providePluginManager(Server server) {
        return server.getPluginManager();
    }

    @Provides
    @Singleton
    public BukkitScheduler provideBukkitScheduler(Server server) {
        return server.getScheduler();
    }
}
