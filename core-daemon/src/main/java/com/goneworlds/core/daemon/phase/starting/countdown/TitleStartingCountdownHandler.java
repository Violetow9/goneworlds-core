package com.goneworlds.core.daemon.phase.starting.countdown;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.TitlePart;
import org.bukkit.Server;

import java.time.Duration;

/**
 * Created by Violetow9 on 28/04/2025
 */

@Singleton
public class TitleStartingCountdownHandler implements StartingCountdownHandler {
    private final Server server;

    @Inject
    public TitleStartingCountdownHandler(Server server) {
        this.server = server;
    }

    @Override
    public void onTick(int tick) {
        this.server.sendTitlePart(
                TitlePart.TIMES,
                Title.Times.times(
                        Duration.ofMillis(1),
                        Duration.ofSeconds(1),
                        Duration.ofMillis(1)
                )
        );
        this.server.sendTitlePart(
                TitlePart.SUBTITLE,
                Component.text("...", NamedTextColor.GRAY)
        );
        this.server.sendTitlePart(
                TitlePart.TITLE,
                Component.text(tick, NamedTextColor.YELLOW)
        );
    }

    @Override
    public void onComplete() {
        this.server.resetTitle();
    }
}
