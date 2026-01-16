package com.goneworlds.core.daemon.player;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public interface GamePlayerEntity {
    void sendMessage(@NotNull Component message);

    void sendActionBar(@NotNull Component message);

    void applySpeedBoost(double speedMultiplier);

    void increaseHealth(int amount);
}
