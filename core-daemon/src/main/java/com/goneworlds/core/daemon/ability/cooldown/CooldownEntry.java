package com.goneworlds.core.daemon.ability.cooldown;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record CooldownEntry(
        @NotNull UUID playerId,
        @NotNull String abilityId,
        long expiresAtMillis
) {

    public boolean isExpired() {
        return System.currentTimeMillis() >= expiresAtMillis;
    }

    public long remainingMillis() {
        return Math.max(0, expiresAtMillis - System.currentTimeMillis());
    }

    public int remainingTicks() {
        return (int) (remainingMillis() / 50);
    }
}
