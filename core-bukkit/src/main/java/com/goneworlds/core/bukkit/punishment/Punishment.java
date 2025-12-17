package com.goneworlds.core.bukkit.punishment;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;

/**
 * Created by Violetow9 on 11/4/25
 */

public record Punishment(
        @NotNull PunishmentType type,
        @NotNull Instant issuedAt,
        @NotNull Instant expiresAt,
        @NotNull String reason,
        @NotNull PunishmentIssuer issuer
) {

    public boolean isActive() {
        return Instant.now().isBefore(expiresAt);
    }

    public @NotNull String formatDuration() {
        if (expiresAt.equals(Instant.MAX)) {
            return "permanent";
        }

        long seconds = expiresAt.getEpochSecond() - issuedAt.getEpochSecond();

        long days = seconds / 86400;
        seconds %= 86400;
        long hours = seconds / 3600;
        seconds %= 3600;
        long minutes = seconds / 60;
        seconds %= 60;

        StringBuilder sb = new StringBuilder();
        if (days > 0) {
            sb.append(days).append("d ");
        }
        if (hours > 0) {
            sb.append(hours).append("h ");
        }
        if (minutes > 0) {
            sb.append(minutes).append("m ");
        }
        if (seconds > 0 || sb.isEmpty()) {
            sb.append(seconds).append("s");
        }

        return sb.toString().trim();
    }
}
