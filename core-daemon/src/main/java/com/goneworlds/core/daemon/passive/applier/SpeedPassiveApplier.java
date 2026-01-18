package com.goneworlds.core.daemon.passive.applier;

import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
public class SpeedPassiveApplier implements PassiveApplier {
    private final float speedMultiplier;

    @Override
    public void applyPassive(@NotNull GamePlayer gamePlayer) {
        gamePlayer.entity().applySpeedBoost(this.speedMultiplier);
    }
}
