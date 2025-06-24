package com.goneworlds.daemon.player.position;

import com.goneworlds.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 2/26/25
 */

public interface GamePlayerPositionProvider {
    @NotNull Optional<GamePlayerPosition> getPosition(@NotNull GamePlayer gamePlayer);
}
