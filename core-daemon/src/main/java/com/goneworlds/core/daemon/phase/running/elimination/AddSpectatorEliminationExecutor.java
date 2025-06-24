package com.goneworlds.core.daemon.phase.running.elimination;

import com.goneworlds.core.daemon.phase.running.spectator.SpectatorService;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;

/**
 * Created by Violetow9 on 01/02/2025
 */

@RequiredArgsConstructor
public class AddSpectatorEliminationExecutor implements EliminationExecutor {
    private final SpectatorService spectatorService;
    private final Player player;
    private final GamePlayer target;

    @Override
    public void execute() {
        this.spectatorService.addSpectator(this.player, this.target);
    }
}
