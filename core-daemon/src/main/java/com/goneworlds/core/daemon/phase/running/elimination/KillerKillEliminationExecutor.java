package com.goneworlds.core.daemon.phase.running.elimination;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

/**
 * Created by Violetow9 on 1/29/25
 */

@RequiredArgsConstructor
public class KillerKillEliminationExecutor implements EliminationExecutor {
    private final PlayerAdapter playerAdapter;
    private final GamePlayer victim;
    private final GamePlayer killer;

    @Override
    public void execute() {
        Player bukkitKiller = this.playerAdapter.fromUuid(this.killer.id()).orElse(null);
        if (bukkitKiller == null || !bukkitKiller.isConnected()) {
            return;
        }

        bukkitKiller.playSound(bukkitKiller, Sound.ENTITY_PLAYER_LEVELUP, 0.2f, 1);
        bukkitKiller.sendActionBar(Component.text("You killed", NamedTextColor.GREEN)
                .append(Component.space())
                .append(this.victim.teamPrefixDisplayName())
        );
    }
}
