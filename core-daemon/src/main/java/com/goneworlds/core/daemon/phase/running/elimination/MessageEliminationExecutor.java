package com.goneworlds.core.daemon.phase.running.elimination;

import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 1/29/25
 */

@RequiredArgsConstructor
public class MessageEliminationExecutor implements EliminationExecutor {
    private final Plugin plugin;
    private final GamePlayer eliminatedPlayer;
    private final EliminationMessageBuilder eliminationMessageBuilder;

    @Override
    public void execute() {
        Component eliminationMessage = this.eliminationMessageBuilder.createEliminationMessage(this.eliminatedPlayer);
        this.plugin.getServer().broadcast(eliminationMessage);
    }
}
