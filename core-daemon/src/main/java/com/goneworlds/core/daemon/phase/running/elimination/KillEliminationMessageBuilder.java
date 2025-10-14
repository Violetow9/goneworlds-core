package com.goneworlds.core.daemon.phase.running.elimination;

import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/19/25
 */

@RequiredArgsConstructor
public class KillEliminationMessageBuilder implements EliminationMessageBuilder {
    private final GamePlayer killerPlayer;

    @Override
    public @NotNull Component createEliminationMessage(@NotNull GamePlayer eliminatedPlayer) {
        return eliminatedPlayer.teamPrefixDisplayName()
                .appendSpace()
                .append(Component.text("was killed by", NamedTextColor.WHITE))
                .appendSpace()
                .append(this.killerPlayer.teamPrefixDisplayName());
    }
}
