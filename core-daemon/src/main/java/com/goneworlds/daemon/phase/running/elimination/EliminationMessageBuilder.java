package com.goneworlds.daemon.phase.running.elimination;

import com.goneworlds.daemon.player.GamePlayer;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/19/25
 */

public interface EliminationMessageBuilder {
    @NotNull Component createEliminationMessage(@NotNull GamePlayer gamePlayer);
}
