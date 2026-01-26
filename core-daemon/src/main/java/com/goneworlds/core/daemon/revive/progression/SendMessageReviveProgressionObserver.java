package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.TitlePart;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;

import static net.kyori.adventure.text.Component.text;

@Singleton
public class SendMessageReviveProgressionObserver implements ReviveProgressionObserver {
    private final PlayerAdapter playerAdapter;
    private final PhaseConfig phaseConfig;

    @Inject
    public SendMessageReviveProgressionObserver(PlayerAdapter playerAdapter, PhaseConfig phaseConfig) {
        this.playerAdapter = playerAdapter;
        this.phaseConfig = phaseConfig;
    }

    @Override
    public void onProgressionUpdated(@NotNull ReviveEntry reviveEntry) {
        int ticksLeft = this.phaseConfig.running().revive().requiredTicksToRevive() - reviveEntry.progression().get();

        Player player = this.playerAdapter.fromUuid(reviveEntry.initiator().id()).orElseThrow();
        player.sendActionBar(text("Reviving:", NamedTextColor.YELLOW)
                .appendSpace()
                .append(text(reviveEntry.target().name(), NamedTextColor.GREEN))
                .appendSpace()
                .append(text("(" + ticksLeft + "s)", NamedTextColor.YELLOW))
                .appendNewline()
                .append(text("DO NOT LEAVE THE REVIVE AREA", NamedTextColor.RED, TextDecoration.BOLD)));

        Player targetPlayer = this.playerAdapter.fromUuid(reviveEntry.target().id()).orElseThrow();

        targetPlayer.sendTitlePart(TitlePart.TITLE, text(ticksLeft, NamedTextColor.YELLOW));
        targetPlayer.sendTitlePart(TitlePart.SUBTITLE, text("You are being revived by", NamedTextColor.YELLOW)
                .appendSpace()
                .append(text(reviveEntry.initiator().name(), NamedTextColor.GREEN)));
        targetPlayer.sendTitlePart(TitlePart.TIMES, Title.Times.times(
                Duration.ofMillis(100),
                Duration.ofSeconds(1),
                Duration.ofMillis(100)
        ));
    }

    @Override
    public void onProgressionStopped(@NotNull ReviveEntry entry) {
        Player player = this.playerAdapter.fromUuid(entry.initiator().id()).orElseThrow();
        player.sendActionBar(text("Revive cancelled.", NamedTextColor.RED));

        Player targetPlayer = this.playerAdapter.fromUuid(entry.target().id()).orElseThrow();
        targetPlayer.sendTitlePart(TitlePart.TITLE, text("Revive cancelled.", NamedTextColor.RED));
        targetPlayer.sendTitlePart(TitlePart.SUBTITLE, text("", NamedTextColor.YELLOW));
    }
}
