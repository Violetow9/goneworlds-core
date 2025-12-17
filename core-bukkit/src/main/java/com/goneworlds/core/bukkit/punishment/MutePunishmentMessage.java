package com.goneworlds.core.bukkit.punishment;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.newline;
import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 12/17/25
 */

@RequiredArgsConstructor
public class MutePunishmentMessage implements PunishmentMessage {
    private final Punishment punishment;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return newline()
                .append(text("You have been muted for the following reason:", NamedTextColor.RED))
                .append(newline())
                .append(text(this.punishment.reason(), NamedTextColor.YELLOW))
                .append(newline())
                .append(text("Issued by: " + this.punishment.issuer().name()))
                .append(newline())
                .append(text("Duration: " + this.punishment.formatDuration()));
    }
}
