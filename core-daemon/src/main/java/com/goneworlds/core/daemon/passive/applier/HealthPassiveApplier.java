package com.goneworlds.core.daemon.passive.applier;

import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
public class HealthPassiveApplier implements PassiveApplier {
    private final int healthIncrease;

    @Override
    public void applyPassive(@NotNull GamePlayer gamePlayer) {
        gamePlayer.entity().increaseHealth(this.healthIncrease);
    }
}
