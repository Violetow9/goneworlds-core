package com.goneworlds.core.daemon.ability.cooldown;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Singleton
public class CooldownService {
    private final CooldownRepository cooldownRepository;

    @Inject
    public CooldownService(CooldownRepository cooldownRepository) {
        this.cooldownRepository = cooldownRepository;
    }

    public boolean isOnCooldown(@NotNull UUID playerId, @NotNull String abilityId) {
        return this.cooldownRepository.find(playerId, abilityId).isPresent();
    }

    public void setCooldown(@NotNull UUID playerId, @NotNull String abilityId, int ticks) {
        if (ticks <= 0) return;

        long expiresAt = System.currentTimeMillis() + (ticks * 50L);
        this.cooldownRepository.add(new CooldownEntry(playerId, abilityId, expiresAt));
    }

    public int getRemainingTicks(@NotNull UUID playerId, @NotNull String abilityId) {
        return this.cooldownRepository.find(playerId, abilityId)
                .map(CooldownEntry::remainingTicks)
                .orElse(0);
    }

    public void clearCooldown(@NotNull UUID playerId, @NotNull String abilityId) {
        this.cooldownRepository.remove(playerId, abilityId);
    }

    public void clearAllCooldowns(@NotNull UUID playerId) {
        this.cooldownRepository.clearPlayer(playerId);
    }
}
