package com.goneworlds.core.daemon.phase.running.border;

import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Server;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 5/27/25
 */

public class MessageBorderShrinkListener implements Listener {
    private final Server server;
    private final Component borderPrefix;

    @Inject
    public MessageBorderShrinkListener(
            Server server,
            @BorderBinding Component borderPrefix
    ) {
        this.server = server;
        this.borderPrefix = borderPrefix;
    }

    @EventHandler
    public void onStart(BorderShrinkStartEvent event) {
        this.server.sendActionBar(this.borderPrefix.append(Component.space())
                .append(Component.text("The border is", NamedTextColor.WHITE))
                .append(Component.space())
                .append(Component.text("shrinking!", NamedTextColor.RED))
        );
    }

    @EventHandler
    public void onStop(BorderShrinkStopEvent event) {
        this.server.sendActionBar(this.borderPrefix.append(Component.space())
                .append(Component.text("The border has", NamedTextColor.WHITE))
                .append(Component.space())
                .append(Component.text("stopped shrinking!", NamedTextColor.GREEN))
        );
    }

    @EventHandler
    public void onCountdown(BorderShrinkCountdownEvent event) {
        int secondsRemaining = event.getSecondsRemaining();

        Component message = this.borderPrefix.append(Component.space())
                .append(Component.text("The border will start to shrink in", NamedTextColor.WHITE))
                .append(Component.space());

        if (secondsRemaining >= 60) {
            List<Integer> broadcastTimes = List.of(
                    (int) TimeUnit.MINUTES.toSeconds(15),
                    (int) TimeUnit.MINUTES.toSeconds(10),
                    (int) TimeUnit.MINUTES.toSeconds(5),
                    (int) TimeUnit.MINUTES.toSeconds(3),
                    (int) TimeUnit.MINUTES.toSeconds(2),
                    (int) TimeUnit.MINUTES.toSeconds(1)
            );
            if (broadcastTimes.contains(secondsRemaining)) {
                this.server.sendActionBar(message
                        .append(Component.text(
                                TimeUnit.SECONDS.toMinutes(secondsRemaining),
                                NamedTextColor.DARK_AQUA))
                        .append(Component.space())
                        .append(Component.text("minutes!", NamedTextColor.WHITE))
                );
            }
        }

        if (secondsRemaining == 30 || secondsRemaining == 15 || secondsRemaining <= 5) {
            this.server.sendActionBar(message
                    .append(Component.text(secondsRemaining, NamedTextColor.DARK_AQUA))
                    .append(Component.space())
                    .append(Component.text("seconds!", NamedTextColor.WHITE))
            );
        }
    }
}
