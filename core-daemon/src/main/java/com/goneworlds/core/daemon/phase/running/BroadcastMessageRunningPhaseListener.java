package com.goneworlds.core.daemon.phase.running;

import com.goneworlds.core.daemon.phase.PhaseEndEvent;
import com.goneworlds.core.daemon.phase.PhaseStartEvent;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.TitlePart;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.time.Duration;

/**
 * Created by Violetow9 on 22/01/2025
 */

public class BroadcastMessageRunningPhaseListener implements Listener {
    private final Plugin plugin;

    @Inject
    public BroadcastMessageRunningPhaseListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onStart(PhaseStartEvent event) {
        this.plugin.getServer().sendTitlePart(
                TitlePart.TIMES,
                Title.Times.times(
                        Duration.ofMillis(1),
                        Duration.ofSeconds(3),
                        Duration.ofMillis(1)
                )
        );
        this.plugin.getServer().sendTitlePart(
                TitlePart.SUBTITLE,
                Component.text("Good luck !", NamedTextColor.GRAY)
        );
        this.plugin.getServer().sendTitlePart(
                TitlePart.TITLE,
                Component.text("GO !", NamedTextColor.GREEN)
        );
        this.plugin.getServer().sendMessage(
                Component.text("The game has", NamedTextColor.WHITE)
                        .append(Component.space())
                        .append(Component.text("begun!", NamedTextColor.GREEN))
        );
    }

    @EventHandler
    public void onEnd(PhaseEndEvent event) {
        this.plugin.getServer().sendMessage(
                Component.text("The game has", NamedTextColor.WHITE)
                        .append(Component.space())
                        .append(Component.text("ended!", NamedTextColor.RED))
        );
    }
}
