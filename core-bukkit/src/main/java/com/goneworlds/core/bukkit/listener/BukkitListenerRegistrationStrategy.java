package com.goneworlds.core.bukkit.listener;

import com.google.inject.Inject;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 13/06/2024
 */

public class BukkitListenerRegistrationStrategy implements ListenerRegistrationStrategy {
    private final Plugin plugin;

    @Inject
    public BukkitListenerRegistrationStrategy(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void register(@NotNull Listener listener) {
        this.plugin.getServer().getPluginManager().registerEvents(listener, this.plugin);
    }

    @Override
    public void unregister(@NotNull Listener listener) {
        HandlerList.unregisterAll(listener);
    }
}
