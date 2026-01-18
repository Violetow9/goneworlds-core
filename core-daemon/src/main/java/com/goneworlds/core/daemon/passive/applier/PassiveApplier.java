package com.goneworlds.core.daemon.passive.applier;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

public interface PassiveApplier {
    void applyPassive(@NotNull GamePlayer gamePlayer);
}
