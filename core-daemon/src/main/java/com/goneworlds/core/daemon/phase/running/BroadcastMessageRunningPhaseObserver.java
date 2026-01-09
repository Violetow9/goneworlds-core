package com.goneworlds.core.daemon.phase.running;

import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.plugin.Plugin;

import java.time.Duration;

/**
 * Created by Violetow9 on 22/01/2025
 */

@Singleton
public class BroadcastMessageRunningPhaseObserver implements PhaseObserver {
    private final Plugin plugin;

    @Inject
    public BroadcastMessageRunningPhaseObserver(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void onStart() {
        this.plugin.getServer().showTitle(Title.title(
                Component.text("GO !", NamedTextColor.GREEN),
                Component.text("Good luck !", NamedTextColor.GRAY),
                Title.Times.times(
                        Duration.ofMillis(1),
                        Duration.ofSeconds(3),
                        Duration.ofMillis(1)
                )
        ));
        this.plugin.getServer().sendMessage(
                Component.text("The game has", NamedTextColor.WHITE)
                        .appendSpace()
                        .append(Component.text("begun!", NamedTextColor.GREEN))
        );
    }

    @Override
    public void onEnd() {
        this.plugin.getServer().sendMessage(
                Component.text("The game has", NamedTextColor.WHITE)
                        .appendSpace()
                        .append(Component.text("ended!", NamedTextColor.RED))
        );
    }
}
