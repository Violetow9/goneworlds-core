package com.goneworlds.core.daemon.phase.running.elimination;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.TitlePart;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.time.Duration;

/**
 * Created by Violetow9 on 1/29/25
 */

@RequiredArgsConstructor
public class VictimKillEliminationExecutor implements EliminationExecutor {
    private final PlayerAdapter playerAdapter;
    private final GamePlayer victim;
    private final GamePlayer killer;

    @Override
    public void execute() {
        Player bukkitVictim = this.playerAdapter.fromUuid(this.victim.id()).orElse(null);
        if (bukkitVictim == null || !bukkitVictim.isConnected()) {
            return;
        }

        bukkitVictim.playSound(bukkitVictim, Sound.ENTITY_ENDERMAN_DEATH, 0.2f, 1);
        bukkitVictim.sendTitlePart(TitlePart.TITLE, Component.text("YOU ARE DEAD!", NamedTextColor.RED));
        bukkitVictim.sendTitlePart(TitlePart.SUBTITLE, Component.text("You were killed by", NamedTextColor.WHITE)
                .append(Component.space())
                .append(this.killer.teamPrefixDisplayName())
        );
        bukkitVictim.sendTitlePart(TitlePart.TIMES, Title.Times.times(
                Duration.ofSeconds(1),
                Duration.ofSeconds(3),
                Duration.ofSeconds(1))
        );
    }
}
