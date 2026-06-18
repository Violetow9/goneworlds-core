package com.goneworlds.core.bukkit.lock;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
import java.util.UUID;

/**
 * Created by Violetow9 on 05/12/2025
 */

@Singleton
public class CaffeineInteractionLocker implements InteractionLocker {
    private static final Object LOCK_VALUE = new Object();

    private final Cache<UUID, Object> lockCache;

    public CaffeineInteractionLocker() {
        this.lockCache = Caffeine.newBuilder()
                .expireAfterWrite(Duration.ofSeconds(3))
                .initialCapacity(10)
                .maximumSize(100)
                .build();
    }

    @Override
    public boolean tryLock(@NotNull Player player) {
        return this.lockCache.asMap().putIfAbsent(player.getUniqueId(), LOCK_VALUE) == null;
    }

    @Override
    public void unlock(@NotNull Player player) {
        this.lockCache.invalidate(player.getUniqueId());
    }

    @Override
    public boolean isLocked(@NotNull Player player) {
        return this.lockCache.getIfPresent(player.getUniqueId()) != null;
    }
}
