package com.goneworlds.core.daemon.passive;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

@Singleton
public class PassiveService {

    public void applyPassive(@NotNull GamePlayer gamePlayer) {
        for (Passive passive : gamePlayer.hero().passives()) {
            passive.passiveApplier().applyPassive(gamePlayer);
        }
    }
}
